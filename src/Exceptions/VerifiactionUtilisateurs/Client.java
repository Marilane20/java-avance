package Exceptions.VerifiactionUtilisateurs;

public class Client {

    public static void main (String[] args) {

        User client = new User("marilane",true);
         final ServicePaiement service = new ServicePaiement();
        try{

            service.effectuerPayement(client,1000);
        }catch (UtilisateurNonVerifieException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        System.out.println("merci d'avoir tester notre programme sur l'apprentissage des exceptions");


    }

}
