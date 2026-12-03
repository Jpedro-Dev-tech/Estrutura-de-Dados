import java.util.ArrayList;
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
}