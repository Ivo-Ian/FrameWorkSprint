package mg.ivo.demo;

import mg.ivo.framework.Controlleur;
import mg.ivo.framework.Route;

/** Controlleur de demo utilise par les sprints suivants. */
@Controlleur
public class PageControlleur {

    @Route("/salut")
    public String salut() {
        return "Salut depuis le mini-framework (sprint 3) !";
    }

    @Route(url = "/heure", verbe = mg.ivo.framework.Verbe.GET)
    public String heure() {
        return "Il est " + new java.util.Date();
    }

    @Route(url = "/echo", verbe = mg.ivo.framework.Verbe.POST)
    public String echo() {
        return "Requete POST recue sur /echo";
    }
}
