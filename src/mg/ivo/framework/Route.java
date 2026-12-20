package mg.ivo.framework;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Associe une URL (et un verbe HTTP) a une methode de controlleur. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Route {
    String url();
    Verbe verbe() default Verbe.TOUS;
}
