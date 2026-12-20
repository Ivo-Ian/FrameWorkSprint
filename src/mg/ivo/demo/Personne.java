package mg.ivo.demo;

/** Exemple d'objet lie au formulaire pour le sprint 7-bis. */
public class Personne {

    private String nom;
    private int age;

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

    @Override
    public String toString() {
        return "Personne{nom=" + nom + ", age=" + age + "}";
    }
}
