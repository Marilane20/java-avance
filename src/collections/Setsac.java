package collections;


import java.util.HashSet;
import java.util.Set;

public class Setsac {

    public static void main(String args[]) {
        Set<String> tokensActif = new HashSet<>();

        tokensActif.add("TK-123");
        tokensActif.add("TK-456");
        tokensActif.add("TK-789");
        //affichage de notre set
        System.out.println(tokensActif);

        //ajout d'un token exisant

        tokensActif.add("TK-123");
        //affichage du sac apres l'ajout
        System.out.println(tokensActif);

        //recherche si un token est valide

       boolean reponse = tokensActif.contains("TK-123");
       if (reponse) {
           System.out.println("token valide");
       }

       // suppression du token
        tokensActif.remove("TK-123");
       System.out.println(tokensActif);

       for (String token : tokensActif) {
           System.out.println(token);
       }
    }


}
