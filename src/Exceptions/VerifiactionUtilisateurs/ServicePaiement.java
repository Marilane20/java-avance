package Exceptions.VerifiactionUtilisateurs;

public class ServicePaiement {

    private double soldeCompteService = 50000;

    public void effectuerPayement(User expediteurs, double montant) {

        if (expediteurs.getEstVerifier() == false){
            throw new UtilisateurNonVerifieException("utilisateur " +expediteurs.getNom()+ " non verifes");
        }
        if ( montant <=0) {
            throw new IllegalArgumentException("montant non valid:" +montant);
        }
        if(this.soldeCompteService < montant){
            throw new IllegalArgumentException("solde insuffisant sur le compte");
        }

        System.out.println("virement de " + montant + " fcfa effectue avec suces!!!");

    }
}
