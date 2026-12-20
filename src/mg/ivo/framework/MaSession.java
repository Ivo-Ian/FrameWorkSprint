package mg.ivo.framework;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/** Acces simplifie a la session HTTP, injectable dans les methodes. */
public class MaSession {

    private final HttpSession session;

    public MaSession(HttpServletRequest requete) {
        this.session = requete.getSession(true);
    }

    public void poser(String cle, Object valeur) {
        session.setAttribute(cle, valeur);
    }

    public Object prendre(String cle) {
        return session.getAttribute(cle);
    }

    public void vider() {
        session.invalidate();
    }

    public boolean contient(String cle) {
        return session.getAttribute(cle) != null;
    }
}
