package mg.ivo.framework;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/** Recherche de classes ou de methodes portant une annotation donnee. */
public class AnnotationFinder {

    public static List<Class<?>> classesAvecAnnotation(List<Class<?>> candidats,
                                                       Class<? extends Annotation> annotation) {
        List<Class<?>> resultat = new ArrayList<Class<?>>();
        if (candidats == null) {
            return resultat;
        }
        for (Class<?> candidat : candidats) {
            if (candidat.isAnnotationPresent(annotation)) {
                resultat.add(candidat);
            }
        }
        return resultat;
    }

    public static List<Method> methodesAvecAnnotation(Class<?> classe,
                                                      Class<? extends Annotation> annotation) {
        List<Method> resultat = new ArrayList<Method>();
        for (Method methode : classe.getDeclaredMethods()) {
            if (methode.isAnnotationPresent(annotation)) {
                resultat.add(methode);
            }
        }
        return resultat;
    }
}
