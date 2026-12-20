package mg.ivo.demo;

import java.util.HashMap;
import java.util.Map;
import mg.ivo.framework.ApiRest;
import mg.ivo.framework.Controlleur;
import mg.ivo.framework.ModelAndView;
import mg.ivo.framework.Route;

/** Controlleur de demo : vues, JSON, Spring, parametres simples et objets. */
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

    /** Exemple sprint7-bis : champs pers.nom et pers.age. */
    @Route(url = "/personne", verbe = mg.ivo.framework.Verbe.POST)
    public ModelAndView recevoirPersonne(Personne pers) {
        String texte = pers == null ? "aucune donnee" : pers.toString();
        return new ModelAndView("bonjour.jsp").ajouter("message", "Recu : " + texte);
    }

    @Route("/api/salut")
    @ApiRest
    public Map<String, Object> apiSalut() {
        Map<String, Object> reponse = new HashMap<String, Object>();
        reponse.put("message", "salut");
        return reponse;
    }
}
