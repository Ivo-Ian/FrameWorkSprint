package mg.ivo.demo;

import javax.servlet.http.Part;
import mg.ivo.framework.Controlleur;
import mg.ivo.framework.ModelAndView;
import mg.ivo.framework.Route;

/** Controlleur de demo avec upload de fichier (sprint 8). */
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

    @Route("/upload")
    public ModelAndView upload() {
        return new ModelAndView("upload.jsp");
    }

    /** Exemple sprint8 : champ fichier du formulaire d'upload. */
    @Route(url = "/envoi", verbe = mg.ivo.framework.Verbe.POST)
    public ModelAndView envoi(Part fichier) throws Exception {
        String texte = fichier == null ? "aucun fichier"
                : fichier.getSubmittedFileName() + " (" + fichier.getSize() + " octets)";
        return new ModelAndView("bonjour.jsp").ajouter("message", "Fichier recu : " + texte);
    }
}
