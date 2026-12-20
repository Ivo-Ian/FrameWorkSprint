package mg.ivo.framework;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

/**
 * Sprint 7-ameliore : binding recursif et listes.
 * Conventions de nommage des champs HTML :
 *   - objet imbrique      : pers.adresse.ville
 *   - plusieurs objets    : pers[0].nom, pers[1].nom, ...
 *   - liste imbriquee     : pers.adresses[0].ville
 */
public class ObjetBinder {

    /** Construit un objet du type donne a partir du chemin de parametres. */
    public static Object construire(HttpServletRequest requete, String chemin, Class<?> type)
            throws Exception {
        Object instance = type.newInstance();
        boolean rempli = false;
        for (Field champ : type.getDeclaredFields()) {
            Class<?> typeChamp = champ.getType();
            String cheminChamp = chemin + "." + champ.getName();
            if (estSimple(typeChamp)) {
                String brut = requete.getParameter(cheminChamp);
                if (brut != null) {
                    champ.setAccessible(true);
                    champ.set(instance, Binder.convertir(brut, typeChamp));
                    rempli = true;
                }
            } else if (List.class.isAssignableFrom(typeChamp)) {
                Class<?> typeElement = typeDesElements(champ.getGenericType());
                if (typeElement != null && contientDesDonnees(requete, cheminChamp + "[")) {
                    List<Object> elements = new ArrayList<Object>();
                    for (int index = 0; ; index++) {
                        String cheminElement = cheminChamp + "[" + index + "]";
                        if (!contientDesDonnees(requete, cheminElement)) {
                            break;
                        }
                        elements.add(construire(requete, cheminElement, typeElement));
                    }
                    champ.setAccessible(true);
                    champ.set(instance, elements);
                    rempli = true;
                }
            } else if (contientDesDonnees(requete, cheminChamp)) {
                champ.setAccessible(true);
                champ.set(instance, construire(requete, cheminChamp, typeChamp));
                rempli = true;
            }
        }
        return rempli ? instance : null;
    }

    /** Construit une liste d'objets pour un parametre de methode de type List<T>. */
    public static List<Object> construireListe(HttpServletRequest requete, String prefixe, Class<?> typeElement)
            throws Exception {
        List<Object> elements = new ArrayList<Object>();
        for (int index = 0; ; index++) {
            String cheminElement = prefixe + "[" + index + "]";
            if (!contientDesDonnees(requete, cheminElement)) {
                break;
            }
            elements.add(construire(requete, cheminElement, typeElement));
        }
        return elements;
    }

    /** Vrai si au moins un parametre de la requete commence par ce prefixe. */
    public static boolean contientDesDonnees(HttpServletRequest requete, String prefixe) {
        for (String nom : requete.getParameterMap().keySet()) {
            if (nom.startsWith(prefixe)) {
                return true;
            }
        }
        return false;
    }

    public static boolean estSimple(Class<?> type) {
        return type.isPrimitive() || type == String.class || Number.class.isAssignableFrom(type)
                || type == Boolean.class || type == Character.class;
    }

    /** Type des elements d'un champ List<T> declare, ou null si inconnu. */
    private static Class<?> typeDesElements(Type generique) {
        if (generique instanceof ParameterizedType) {
            Type argument = ((ParameterizedType) generique).getActualTypeArguments()[0];
            if (argument instanceof Class) {
                return (Class<?>) argument;
            }
        }
        return null;
    }
}
