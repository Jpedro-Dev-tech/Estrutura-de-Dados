/*import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> lista = new ArrayList<String>();
        lista.add("Maça");
        lista.add("Uva");
        lista.add("Banana");
        lista.add("Melancia");
        lista.add("Pera");

        System.out.println(lista.size());
        lista.removeIf(y -> y. charAt(0) == 'P');
        for (String y :  lista) {
            System.out.println(y);
        }
        System.out.println("-----------------");
        //Posição do indici
        System.out.println("Index of Maça: " + lista.indexOf("Maça"));
        System.out.println("Index of Uva: " + lista.indexOf("Uva"));

    }
}*/

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> lista  = new ArrayList<String>();

        lista.add("Bmw");
        lista.add("Ferrari");
        lista.add("Honda Accord");
        lista.add("Honda Civic");
        lista.add("Renault Boreal");

        for (String y : lista) {
            System.out.println(y);
            System.out.println("------------------");
        }
        lista.removeIf(x -> x.charAt(0) == 'H');
        for (String x : lista) {
            System.out.println(x);
        }
        System.out.println("Index of: Bmw" + lista.indexOf("Bmw"));
        System.out.println("Index of: Ferrari" + lista.indexOf("Ferrari"));
    }
}