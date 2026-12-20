package mg.ivo.framework;

import javax.servlet.http.HttpServletRequest;

/** Conversion des parametres de requete vers les types simples Java. */
public class Binder {

    public static Object convertir(String valeur, Class<?> type) {
        if (valeur == null) {
            return valeurParDefaut(type);
        }
        if (type == String.class) {
            return valeur;
        }
        if (type == int.class || type == Integer.class) {
            return Integer.valueOf(valeur);
        }
        if (type == long.class || type == Long.class) {
            return Long.valueOf(valeur);
        }
        if (type == double.class || type == Double.class) {
            return Double.valueOf(valeur);
        }
        if (type == float.class || type == Float.class) {
            return Float.valueOf(valeur);
        }
        if (type == boolean.class || type == Boolean.class) {
            return Boolean.valueOf(valeur);
        }
        return valeur;
    }

    public static Object valeurParDefaut(Class<?> type) {
        if (type == int.class) {
            return Integer.valueOf(0);
        }
        if (type == long.class) {
            return Long.valueOf(0);
        }
        if (type == double.class) {
            return Double.valueOf(0);
        }
        if (type == float.class) {
            return Float.valueOf(0);
        }
        if (type == boolean.class) {
            return Boolean.FALSE;
        }
        return null;
    }

    /** Valeur du parametre de requete portant le meme nom que l'argument. */
    public static String parametre(HttpServletRequest requete, String nom) {
        return requete.getParameter(nom);
    }
}
