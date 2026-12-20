package mg.ivo.framework;

import javax.servlet.ServletContext;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/** Explore les classes compilees du projet (WEB-INF/classes). */
public class ClassExplorer {

    public static List<Class<?>> classesDuProjet(ServletContext contexte) {
        List<Class<?>> resultat = new ArrayList<Class<?>>();
        try {
            String chemin = contexte.getRealPath("/WEB-INF/classes");
            if (chemin == null) {
                return resultat;
            }
            File racine = new File(chemin);
            if (racine.exists()) {
                parcourir(racine, racine, resultat);
            }
        } catch (Exception ignoree) {
            // pas de classes disponibles : on rend une liste vide
        }
        return resultat;
    }

    private static void parcourir(File racine, File dossier, List<Class<?>> resultat) {
        File[] enfants = dossier.listFiles();
        if (enfants == null) {
            return;
        }
        for (File fichier : enfants) {
            if (fichier.isDirectory()) {
                parcourir(racine, fichier, resultat);
            } else if (fichier.getName().endsWith(".class")) {
                String nomClasse = nomRelatif(racine, fichier);
                try {
                    resultat.add(Class.forName(nomClasse));
                } catch (Throwable ignoree) {
                    // classe non chargeable : on passe
                }
            }
        }
    }

    private static String nomRelatif(File racine, File fichier) {
        String relatif = racine.toPath().relativize(fichier.toPath()).toString();
        return relatif.replace(File.separatorChar, '.').replaceAll("\\.class$", "");
    }
}
