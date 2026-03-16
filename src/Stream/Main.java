package Stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<String> prenoms = new ArrayList<>();
        prenoms.add("marilane");
        prenoms.add("alice");
        prenoms.add("yann");
        prenoms.add("russel");
        prenoms.add("harry");

        //filtres sur les prenoms
        List<String> prenomsCourts = prenoms.stream()
                .filter(p -> p.length()<5)
                .collect(Collectors.toList());

        System.out.println("Prenoms : " + prenomsCourts);

        //transfomation des prenoms en majustcule
        List<String> prenomsMajuscules= prenoms.stream()
                .map(p ->p.toUpperCase())
                .collect(Collectors.toList());

        System.out.println("Prenoms : " + prenomsMajuscules);

        //revoit d'un map a partir de notre tableau original

        Map<String,String> mapping = prenoms.stream()
                .collect(Collectors
                        .toMap(
                                u -> u.toLowerCase(),
                                 u -> u.toUpperCase()

                        ));

        System.out.println("Mapping : " + mapping);

        //affichage des elment tu tabelau initial

        System.out.println("Affichage des prenoms");
        prenoms.stream().forEach(System.out::println);
    }
}
