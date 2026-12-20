package mg.ivo.demo;

/** Objet imbrique pour la demo du sprint 7-ameliore. */
public class Adresse {

    private String lot;
    private String ville;

    public String getLot() {
        return lot;
    }

    public void setLot(String lot) {
        this.lot = lot;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    @Override
    public String toString() {
        return "Adresse{lot=" + lot + ", ville=" + ville + "}";
    }
}
