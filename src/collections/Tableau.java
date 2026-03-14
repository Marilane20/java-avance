package collections;

import java.util.ArrayList;
import java.util.List;

public class Tableau {


    public static void main(String args[]) {

        List<String> fileAttente = new ArrayList<>();

        //ajout des persoones dans la listes d'attente.

        fileAttente.add("marilane");
        fileAttente.add("yann");
        fileAttente.add("daniel");

        System.out.println(fileAttente);

        //ajoute du client VIP a la premiere place de la file d'attente

        fileAttente.add(0,"russel");
        System.out.println(fileAttente);
        System.out.println("nouveau client a la deuxieme position");
        System.out.println(fileAttente.get(1));

        //affichage de tout la liste avec la boucle foreach

        for (String client : fileAttente){
            System.out.println(client);
        }
    }
}
