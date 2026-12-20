package mg.ivo.demo;

import mg.ivo.framework.Controlleur;
import mg.ivo.framework.Route;

/** Controlleur de demo utilise par les sprints suivants. */
@Controlleur
public class PageControlleur {

    @Route("/salut")
    public void salut() {
    }

    @Route("/heure")
    public void heure() {
    }
}
