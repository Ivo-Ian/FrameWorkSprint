package mg.ivo.framework;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Sprint 1 : le front controller charge toutes les classes du projet au demarrage
 * et garde celles annotees avec @Controlleur.
 */
public class FrontServlet extends HttpServlet {

    private List<Class<?>> controlleurs;

    @Override
    public void init() throws ServletException {
        List<Class<?>> toutes = ClassExplorer.classesDuProjet(getServletContext());
        controlleurs = AnnotationFinder.classesAvecAnnotation(toutes, Controlleur.class);
    }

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
        sortie.println("FrontServlet (sprint 1) : controlleurs detectes");
        if (controlleurs == null || controlleurs.isEmpty()) {
            sortie.println("aucun @Controlleur trouve");
        } else {
            for (Class<?> controleur : controlleurs) {
                sortie.println("- " + controleur.getName());
            }
        }
    }
}
