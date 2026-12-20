package mg.ivo.framework;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

/**
 * Initialise le framework au demarrage et publie la table de routage dans le
 * contexte, pour que le servlet frontal n'ait plus qu'a la lire.
 */
public class InitListener implements ServletContextListener {

    public static final String CLE_ROUTES = "fw.routes";

    public void contextInitialized(ServletContextEvent evenement) {
        ServletContext contexte = evenement.getServletContext();
        Map<CleRoute, RouteRef> routes = new HashMap<CleRoute, RouteRef>();
        List<Class<?>> toutes = ClassExplorer.classesDuProjet(contexte);
        List<Class<?>> controlleurs = AnnotationFinder.classesAvecAnnotation(toutes, Controlleur.class);
        for (Class<?> controleur : controlleurs) {
            for (Method methode : AnnotationFinder.methodesAvecAnnotation(controleur, Route.class)) {
                Route route = methode.getAnnotation(Route.class);
                routes.put(new CleRoute(route.url(), route.verbe()), new RouteRef(controleur, methode));
            }
        }
        contexte.setAttribute(CLE_ROUTES, routes);
    }

    public void contextDestroyed(ServletContextEvent evenement) {
    }
}
