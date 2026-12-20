successfully downloaded text file (SHA: 31eba01b1ec7b439f217991fc99c356e7e75b1af)package mg.ivo.framework;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.context.WebApplicationContext;

/**
 * Sprint 7-ameliore : binding recursif, objets imbriques et listes d'objets,
 * y compris plusieurs objets du meme type cote a cote (pers[0], pers[1], ...).
 */
@MultipartConfig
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

    /**
     * Sprint 10 : verifie @ConnexionRequise et @RoleRequise avant l'invocation.
     * Convention : la session contient "utilisateur" (String) et "roles" (liste de String).
     */
    private boolean autorisationOk(RouteRef ref, HttpServletRequest requete, HttpServletResponse reponse)
            throws IOException {
        Method methode = ref.getMethode();
        HttpSession session = requete.getSession(false);
        boolean connexionExigee = methode.isAnnotationPresent(ConnexionRequise.class)
                || ref.getCible().isAnnotationPresent(ConnexionRequise.class);
        if (connexionExigee && (session == null || session.getAttribute("utilisateur") == null)) {
            reponse.sendError(401, "connexion requise pour " + methode.getName());
            return false;
        }
        if (methode.isAnnotationPresent(RoleRequise.class)) {
            java.util.Set<String> rolesUtilisateur = new java.util.HashSet<String>();
            if (session != null && session.getAttribute("roles") instanceof java.util.List) {
                for (Object role : (java.util.List<?>) session.getAttribute("roles")) {
                    rolesUtilisateur.add(String.valueOf(role));
                }
            }
            for (String roleRequis : methode.getAnnotation(RoleRequise.class).value()) {
                if (!rolesUtilisateur.contains(roleRequis)) {
                    reponse.sendError(403, "role requis : " + roleRequis);
                    return false;
                }
            }
        }
        return true;
    }

    private Object[] preparerArguments(Method methode, HttpServletRequest requete)
            throws Exception {
        List<Object> arguments = new ArrayList<Object>();
        for (Parameter parametre : methode.getParameters()) {
            Class<?> type = parametre.getType();
            if (type == WebApplicationContext.class) {
                Object contexteSpring = getServletContext().getAttribute(CLE_SPRING);
                if (contexteSpring == null) {
                    throw new ServletException("Aucun contexte Spring racine disponible");
                }
                arguments.add(contexteSpring);
            } else if (type == HttpServletRequest.class) {
                arguments.add(requete);
            } else if (type == javax.servlet.http.Part.class) {
                arguments.add(requete.getPart(parametre.getName()));
            } else if (parametre.isAnnotationPresent(SessionVar.class)) {
                arguments.add(requete.getSession().getAttribute(parametre.getAnnotation(SessionVar.class).value()));
            } else if (type == MaSession.class) {
                arguments.add(new MaSession(requete));
            } else if (ObjetBinder.estSimple(type)) {
                arguments.add(Binder.convertir(requete.getParameter(parametre.getName()), type));
            } else if (List.class.isAssignableFrom(type)) {
                Class<?> typeElement = typeDesElements(parametre.getParameterizedType());
                if (typeElement == null) {
                    throw new ServletException("List sans type d'element connu pour " + parametre.getName());
                }
                arguments.add(ObjetBinder.construireListe(requete, parametre.getName(), typeElement));
            } else {
                arguments.add(ObjetBinder.construire(requete, parametre.getName(), type));
            }
        }
        return arguments.toArray();
    }

    private Class<?> typeDesElements(Type generique) {
        if (generique instanceof ParameterizedType) {
            Type argument = ((ParameterizedType) generique).getActualTypeArguments()[0];
            if (argument instanceof Class) {
                return (Class<?>) argument;
            }
        }
        return null;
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
        if (!autorisationOk(ref, requete, reponse)) {
            return;
        }
        Object resultat;
        try {
            Object controlleur = MagasinControlleurs.obtenir(ref.getCible());
            resultat = ref.getMethode().invoke(controlleur, preparerArguments(ref.getMethode(), requete));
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
