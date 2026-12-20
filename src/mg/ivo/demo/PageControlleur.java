package mg.ivo.demo;

import javax.servlet.http.Part;
import mg.ivo.framework.Controlleur;
import mg.ivo.framework.MaSession;
import mg.ivo.framework.ModelAndView;
import mg.ivo.framework.Route;
import mg.ivo.framework.SessionVar;

/** Controlleur de demo : sessions utilisateur (sprint 9). */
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

    @Route(url = "/envoi", verbe = mg.ivo.framework.Verbe.POST)
    public ModelAndView envoi(Part fichier) throws Exception {
        String texte = fichier == null ? "aucun fichier"
                : fichier.getSubmittedFileName() + " (" + fichier.getSize() + " octets)";
        return new ModelAndView("bonjour.jsp").ajouter("message", "Fichier recu : " + texte);
    }

    /** Memorise un pseudo en session : /connexion?pseudo=Rakoto */
    @Route("/connexion")
    public ModelAndView connexion(String pseudo, MaSession session) {
        session.poser("pseudo", pseudo);
        return new ModelAndView("bonjour.jsp").ajouter("message", "Connecte en tant que " + pseudo);
    }

    /** Relit le pseudo depuis la session. */
    @Route("/profil")
    public ModelAndView profil(@SessionVar("pseudo") String pseudo) {
        String qui = pseudo == null ? "visiteur" : pseudo;
        return new ModelAndView("bonjour.jsp").ajouter("message", "Profil de " + qui);
    }
}
