package mg.ivo.demo;

import java.util.Arrays;
import mg.ivo.framework.ConnexionRequise;
import mg.ivo.framework.Controlleur;
import mg.ivo.framework.MaSession;
import mg.ivo.framework.ModelAndView;
import mg.ivo.framework.RoleRequise;
import mg.ivo.framework.Route;
import mg.ivo.framework.SessionVar;

/**
 * Controlleur de demo (sprint 11) : ce controlleur est un singleton gere par
 * le framework. Le constructeur ci-dessous ne doit s'afficher qu'une seule
 * fois dans les logs, peu importe le nombre de requetes.
 */
@Controlleur
public class PageControlleur {

    public PageControlleur() {
        System.out.println("[demo] PageControlleur construit une seule fois");
    }

    /** Comptes de demo : rakoto/1234 (admin), raketa/1234 (utilisateur). */
    @Route(url = "/login", verbe = mg.ivo.framework.Verbe.POST)
    public ModelAndView login(String login, String motDePasse, MaSession session) {
        if ("rakoto".equals(login) && "1234".equals(motDePasse)) {
            session.poser("utilisateur", login);
            session.poser("roles", Arrays.asList("admin", "utilisateur"));
            return new ModelAndView("bonjour.jsp").ajouter("message", "Bienvenue admin " + login);
        }
        if ("raketa".equals(login) && "1234".equals(motDePasse)) {
            session.poser("utilisateur", login);
            session.poser("roles", Arrays.asList("utilisateur"));
            return new ModelAndView("bonjour.jsp").ajouter("message", "Bienvenue " + login);
        }
        return new ModelAndView("bonjour.jsp").ajouter("message", "Identifiants refuses");
    }

    @Route("/logout")
    public ModelAndView logout(MaSession session) {
        session.vider();
        return new ModelAndView("bonjour.jsp").ajouter("message", "Deconnecte");
    }

    @Route("/espace")
    @ConnexionRequise
    public ModelAndView espace(@SessionVar("utilisateur") String utilisateur) {
        return new ModelAndView("bonjour.jsp").ajouter("message", "Espace prive de " + utilisateur);
    }

    @Route("/admin")
    @RoleRequise("admin")
    public ModelAndView admin(@SessionVar("utilisateur") String utilisateur) {
        return new ModelAndView("bonjour.jsp").ajouter("message", "Page admin de " + utilisateur);
    }

    @Route("/salut")
    public String salut() {
        return "Salut depuis le mini-framework !";
    }

    @Route("/page")
    public ModelAndView page() {
        return new ModelAndView("bonjour.jsp").ajouter("message", "Bienvenue sur la page de demo");
    }
}
