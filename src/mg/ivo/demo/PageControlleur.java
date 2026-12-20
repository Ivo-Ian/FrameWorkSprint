package mg.ivo.demo;

import java.util.List;
import mg.ivo.framework.Controlleur;
import mg.ivo.framework.ModelAndView;
import mg.ivo.framework.Route;

/** Controlleur de demo avec objets imbriques et listes. */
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

    @Route("/accueil")
    public ModelAndView accueil(String nom) {
        String qui = nom == null ? "inconnu" : nom;
        return new ModelAndView("bonjour.jsp").ajouter("message", "Bonjour " + qui);
    }

    @Route("/formulaire")
    public ModelAndView formulaire() {
        return new ModelAndView("formulaire.jsp");
    }

    /** Plusieurs personnes d'un coup : pers[0].nom, pers[1].nom, ... */
    @Route(url = "/groupe", verbe = mg.ivo.framework.Verbe.POST)
    public ModelAndView groupe(List<Personne> pers) {
        String texte = pers == null ? "aucune donnee" : String.valueOf(pers);
        return new ModelAndView("bonjour.jsp").ajouter("message", "Groupe recu : " + texte);
    }

    @Route(url = "/personne", verbe = mg.ivo.framework.Verbe.POST)
    public ModelAndView recevoirPersonne(Personne pers) {
        String texte = pers == null ? "aucune donnee" : pers.toString();
        return new ModelAndView("bonjour.jsp").ajouter("message", "Recu : " + texte);
    }
}
