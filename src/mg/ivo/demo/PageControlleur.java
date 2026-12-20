package mg.ivo.demo;

import java.util.HashMap;
import java.util.Map;
import mg.ivo.framework.ApiRest;
import mg.ivo.framework.Controlleur;
import mg.ivo.framework.ModelAndView;
import mg.ivo.framework.Route;

/** Controlleur de demo : vues classiques et reponses JSON. */
@Controlleur
public class PageControlleur {

    @Route("/salut")
    public String salut() {
        return "Salut depuis le mini-framework !";
    }

    @Route("/page")
    public ModelAndView page() {
        return new ModelAndView("bonjour.jsp").ajouter("message", "Bienvenue sur la page de demo");
    }

    @Route("/api/salut")
    @ApiRest
    public Map<String, Object> apiSalut() {
        Map<String, Object> reponse = new HashMap<String, Object>();
        reponse.put("message", "salut");
        reponse.put("sprint", 6);
        return reponse;
    }
}
