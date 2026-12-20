package mg.ivo.framework;

import java.util.HashMap;
import java.util.Map;

/** Vue a afficher + donnees a y injecter, retournee par les methodes de controlleur. */
public class ModelAndView {

    private String vue;
    private final Map<String, Object> modele = new HashMap<String, Object>();

    public ModelAndView() {
    }

    public ModelAndView(String vue) {
        this.vue = vue;
    }

    public ModelAndView ajouter(String cle, Object valeur) {
        modele.put(cle, valeur);
        return this;
    }

    public String getVue() {
        return vue;
    }

    public void setVue(String vue) {
        this.vue = vue;
    }

    public Map<String, Object> getModele() {
        return modele;
    }
}
