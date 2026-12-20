package mg.ivo.framework;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Sprint 3 : le routage tient compte du verbe HTTP (GET/POST) et la methode
 * cible est reellement invoquee par reflexion.
 */
public class FrontServlet extends HttpServlet {

    private final Map<CleRoute, RouteRef> routes = new HashMap<CleRoute, RouteRef>();

    @Override
    public void init() throws ServletException {
        List<Class<?>> toutes = ClassExplorer.classesDuProjet(getServletContext());
        List<Class<?>> controlleurs = AnnotationFinder.classesAvecAnnotation(toutes, Controlleur.class);
        for (Class<?> controleur : controlleurs) {
            for (Method methode : AnnotationFinder.methodesAvecAnnotation(controleur, Route.class)) {
                Route route = methode.getAnnotation(Route.class);
                routes.put(new CleRoute(route.url(), route.verbe()), new RouteRef(controleur, methode));
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException {
        traiter(requete, reponse);
    }

    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException {
        traiter(requete, reponse);
    }

    private void traiter(HttpServletRequest requete, HttpServletResponse reponse)
            throws IOException {
        String chemin = requete.getRequestURI().substring(requete.getContextPath().length());
        Verbe verbeDemande = Verbe.valueOf(requete.getMethod());
        RouteRef ref = routes.get(new CleRoute(chemin, verbeDemande));
        reponse.setContentType("text/plain;charset=UTF-8");
        PrintWriter sortie = reponse.getWriter();
        if (ref == null) {
            reponse.setStatus(404);
            sortie.println("404 : aucune route pour " + verbeDemande + " " + chemin);
            sortie.println("URLs disponibles :");
            for (CleRoute cle : routes.keySet()) {
                sortie.println("- [" + cle.getVerbe() + "] " + cle.getUrl());
            }
            return;
        }
        try {
            Object controlleur = ref.getCible().newInstance();
            Object resultat = ref.getMethode().invoke(controlleur);
            if (resultat != null) {
                sortie.println(resultat.toString());
            }
        } catch (Exception e) {
            reponse.setStatus(500);
            sortie.println("Erreur d'invocation : " + e.getCause());
        }
    }
}
