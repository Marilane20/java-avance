package collections;

import java.util.HashMap;
import java.util.Map;

public class Dictionnaire {

    public static void main(String[] args) {
        Map<Integer,String> repertoireEmployes = new HashMap<>();

        repertoireEmployes.put(101,"yann");
        repertoireEmployes.put(102,"marilane");
        repertoireEmployes.put(103,"alice");

        //changement de la valeur de l'employe alice

        repertoireEmployes.put(103,"alice ngonga");

        String employeSelectionne =repertoireEmployes.get(103);
        System.out.println(employeSelectionne);

        String employe2 = repertoireEmployes.get(99);
        System.out.println(employe2);

        for (Integer cle : repertoireEmployes.keySet() ){
            System.out.println(cle);
        }
    }
}
