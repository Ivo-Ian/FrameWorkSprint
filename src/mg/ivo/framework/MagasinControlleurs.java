package mg.ivo.framework;

import java.util.HashMap;
import java.util.Map;

/**
 * Sprint 11 : chaque controlleur n'est instancie qu'une fois.
 * La premiere utilisation cree l'instance (le constructeur ne s'execute donc
 * qu'une seule fois) puis l'instance est conservee dans une map.
 */
public class MagasinControlleurs {

    private static final Map<Class<?>, Object> INSTANCES = new HashMap<Class<?>, Object>();

    public static synchronized Object obtenir(Class<?> type) throws Exception {
        Object existant = INSTANCES.get(type);
        if (existant == null) {
            System.out.println("[framework] premiere instanciation de " + type.getName());
            existant = type.newInstance();
            INSTANCES.put(type, existant);
        }
        return existant;
    }
}
