package mg.ivo.framework;

import java.lang.reflect.Method;

/** Petits utilitaires d'introspection. */
public class Util {

    /** Indique si la methode attend un parametre du type donne. */
    public static boolean methodeAttend(Method methode, Class<?> type) {
        for (Class<?> parametre : methode.getParameterTypes()) {
            if (parametre == type) {
                return true;
            }
        }
        return false;
    }
}
