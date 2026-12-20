package mg.ivo.framework;

import java.lang.reflect.Method;

/** Couple classe + methode associe a une URL. */
public class RouteRef {

    private final Class<?> cible;
    private final Method methode;

    public RouteRef(Class<?> cible, Method methode) {
        this.cible = cible;
        this.methode = methode;
    }

    public Class<?> getCible() {
        return cible;
    }

    public Method getMethode() {
        return methode;
    }
}
