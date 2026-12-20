package mg.ivo.framework;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.context.WebApplicationContext;

/**
 * Variante Spring : si une methode de controlleur attend un parametre de type
 * WebApplicationContext, le framework lui injecte le contexte racine de Spring.
 */
public class FrontServlet extends HttpServlet {

    public static final String CLE_SPRING = "org.springframework.web.context.WebApplicationContext.ROOT";

    private Map<CleRoute, RouteRef> routes;

    @Override
    @SuppressWarnings("unchecked")
    public void init() throws ServletException {
        routes = (Map<CleRoute, RouteRef>) getServletContext().getAttribute(InitListener.CLE_ROUTES);
        if (routes == null) {
            routes = new java.util.HashMap<CleRoute, RouteRef>();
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
            throws ServletException, IOException {
        String chemin = requete.getRequestURI().substring(requete.getContextPath().length());
        Verbe verbeDemande = Verbe.valueOf(requete.getMethod());
        RouteRef ref = routes.get(new CleRoute(chemin, verbeDemande));
        if (ref == null) {
            reponse.sendError(404, "aucune route pour " + chemin);
            return;
        }
        Object resultat;
        try {
            Object controlleur = ref.getCible().newInstance();
            if (Util.methodeAttend(ref.getMethode(), WebApplicationContext.class)) {
                Object contexteSpring = getServletContext().getAttribute(CLE_SPRING);
                if (contexteSpring == null) {
                    throw new ServletException("Aucun contexte Spring racine disponible pour " + chemin);
                }
                resultat = ref.getMethode().invoke(controlleur, contexteSpring);
            } else {
                resultat = ref.getMethode().invoke(controlleur);
            }
        } catch (ServletException e) {
            throw e;
        } catch (Exception e) {
            throw new ServletException("Erreur d'invocation de " + chemin, e);
        }
        if (ref.getMethode().isAnnotationPresent(ApiRest.class)) {
            reponse.setContentType("application/json;charset=UTF-8");
            PrintWriter sortie = reponse.getWriter();
            if (resultat instanceof String) {
                sortie.println(resultat);
            } else {
                sortie.println(Jsoner.serialiser(resultat));
            }
            return;
        }
        if (resultat instanceof ModelAndView) {
            ModelAndView mv = (ModelAndView) resultat;
            for (Map.Entry<String, Object> donnee : mv.getModele().entrySet()) {
                requete.setAttribute(donnee.getKey(), donnee.getValue());
            }
            requete.getRequestDispatcher("/" + mv.getVue()).forward(requete, reponse);
            return;
        }
        reponse.setContentType("text/plain;charset=UTF-8");
        if (resultat != null) {
            reponse.getWriter().println(resultat.toString());
        }
    }
}
