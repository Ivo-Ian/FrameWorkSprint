package mg.ivo.framework;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Sprint 0 : point d'entree unique de l'application.
 * Toutes les requetes HTTP passent par ce servlet, quelle que soit la methode.
 */
public class FrontServlet extends HttpServlet {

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

    private void traiter(HttpServletRequest requete, HttpServletResponse reponse)
            throws IOException {
        reponse.setContentType("text/plain;charset=UTF-8");
        PrintWriter sortie = reponse.getWriter();
        sortie.println("FrontServlet actif (sprint 0)");
        sortie.println("URI demandee   : " + requete.getRequestURI());
        sortie.println("Methode HTTP   : " + requete.getMethod());
        sortie.println("Parametres     : " + requete.getParameterMap().keySet());
    }
}
