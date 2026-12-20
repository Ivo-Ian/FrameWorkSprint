package mg.ivo.demo;

import java.util.List;

/** Objet de demo avec imbrication et liste (sprint 7-ameliore). */
public class Personne {

    private String nom;
    private int age;
    private Adresse adresse;
    private List<Adresse> adresses;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Adresse getAdresse() {
        return adresse;
    }

    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }

    public List<Adresse> getAdresses() {
        return adresses;
    }

    public void setAdresses(List<Adresse> adresses) {
        this.adresses = adresses;
    }

    @Override
    public String toString() {
        return "Personne{nom=" + nom + ", age=" + age + ", adresse=" + adresse + ", adresses=" + adresses + "}";
    }
}
