package mg.ivo.framework;

import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Map;

/** Serialisation JSON minimale, sans dependance externe. */
public class Jsoner {

    public static String serialiser(Object valeur) {
        if (valeur == null) {
            return "null";
        }
        if (valeur instanceof String) {
            return echapper((String) valeur);
        }
        if (valeur instanceof Number || valeur instanceof Boolean) {
            return valeur.toString();
        }
        if (valeur instanceof Map) {
            StringBuilder sb = new StringBuilder("{");
            boolean premier = true;
            for (Object entreeObj : ((Map<?, ?>) valeur).entrySet()) {
                Map.Entry<?, ?> entree = (Map.Entry<?, ?>) entreeObj;
                if (!premier) {
                    sb.append(',');
                }
                premier = false;
                sb.append(echapper(String.valueOf(entree.getKey()))).append(':');
                sb.append(serialiser(entree.getValue()));
            }
            return sb.append('}').toString();
        }
        if (valeur instanceof Collection || valeur.getClass().isArray()) {
            StringBuilder sb = new StringBuilder("[");
            boolean premier = true;
            for (Object element : enCollection(valeur)) {
                if (!premier) {
                    sb.append(',');
                }
                premier = false;
                sb.append(serialiser(element));
            }
            return sb.append(']').toString();
        }
        StringBuilder sb = new StringBuilder("{");
        boolean premier = true;
        for (Method m : valeur.getClass().getMethods()) {
            if (m.getParameterTypes().length == 0 && m.getName().startsWith("get")
                    && !m.getName().equals("getClass") && m.getDeclaringClass() != Object.class) {
                try {
                    if (!premier) {
                        sb.append(',');
                    }
                    premier = false;
                    String cle = Character.toLowerCase(m.getName().charAt(3)) + m.getName().substring(4);
                    sb.append(echapper(cle)).append(':').append(serialiser(m.invoke(valeur)));
                } catch (Exception ignoree) {
                    // attribut ignore
                }
            }
        }
        return sb.append('}').toString();
    }

    private static Collection<?> enCollection(Object valeur) {
        if (valeur instanceof Collection) {
            return (Collection<?>) valeur;
        }
        java.util.List<Object> liste = new java.util.ArrayList<Object>();
        int longueur = java.lang.reflect.Array.getLength(valeur);
        for (int i = 0; i < longueur; i++) {
            liste.add(java.lang.reflect.Array.get(valeur, i));
        }
        return liste;
    }

    private static String echapper(String texte) {
        StringBuilder sb = new StringBuilder("\"");
        for (char c : texte.toCharArray()) {
            if (c == '"' || c == '\\') {
                sb.append('\\');
            }
            if (c == '\n') {
                sb.append('\\n');
                continue;
            }
            if (c == '\r' || c == '\t') {
                sb.append(' ');
                continue;
            }
            sb.append(c);
        }
        return sb.append('"').toString();
    }
}
