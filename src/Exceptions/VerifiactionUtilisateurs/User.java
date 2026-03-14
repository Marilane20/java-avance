package Exceptions.VerifiactionUtilisateurs;

public class User {

    private String nom;
    private Boolean estVerifier;

    public User(String nom, Boolean estVerifier) {

        this.nom = nom;
        this.estVerifier = estVerifier;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Boolean getEstVerifier() {
        return estVerifier;
    }

    public void setEstVerifier(Boolean estVerifier) {
        this.estVerifier = estVerifier;
    }
}
