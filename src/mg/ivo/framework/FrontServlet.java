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
 * Sprint 2 : les URLs annotees avec @Route sont enregistrees dans une table
 * de routage remplie au demarrage, puis consultees a chaque requete.
 */
public class FrontServlet extends HttpServlet {

    private final Map<String, RouteRef> routes = new HashMap<String, RouteRef>();

    @Override
    public void init() throws ServletException {
        List<Class<?>> toutes = ClassExplorer.classesDuProjet(getServletContext());
        List<Class<?>> controlleurs = AnnotationFinder.classesAvecAnnotation(toutes, Controlleur.class);
        for (Class<?> controleur : controlleurs) {
            for (Method methode : AnnotationFinder.methodesAvecAnnotation(controleur, Route.class)) {
                Route route = methode.getAnnotation(Route.class);
                routes.put(route.url(), new RouteRef(controleur, methode));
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
        reponse.setContentType("text/plain;charset=UTF-8");
        PrintWriter sortie = reponse.getWriter();
        RouteRef ref = routes.get(chemin);
        if (ref == null) {
            reponse.setStatus(404);
            sortie.println("404 : aucune route pour " + chemin);
            sortie.println("URLs disponibles :");
            for (String url : routes.keySet()) {
                sortie.println("- " + url);
            }
        } else {
            sortie.println("Route trouvee : " + chemin);
            sortie.println("Classe  : " + ref.getCible().getName());
            sortie.println("Methode : " + ref.getMethode().getName());
        }
    }
}
