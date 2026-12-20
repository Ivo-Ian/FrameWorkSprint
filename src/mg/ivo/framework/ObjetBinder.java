package mg.ivo.framework;

import java.lang.reflect.Field;
import javax.servlet.http.HttpServletRequest;

/**
 * Sprint 7-bis : construction d'un objet depuis les parametres de la requete.
 * Convention de nommage des champs HTML : prefixe.champ (ex : personne.nom).
 */
public class ObjetBinder {

    public static Object construire(HttpServletRequest requete, String prefixe, Class<?> type)
            throws Exception {
        Object instance = type.newInstance();
        boolean rempli = false;
        for (Field champ : type.getDeclaredFields()) {
            String brut = requete.getParameter(prefixe + "." + champ.getName());
            if (brut != null) {
                champ.setAccessible(true);
                champ.set(instance, Binder.convertir(brut, champ.getType()));
                rempli = true;
            }
        }
        return rempli ? instance : null;
    }
}
