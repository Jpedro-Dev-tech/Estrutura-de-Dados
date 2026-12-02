import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        //.add -> adiciona na lista
        //.remove exluir da lista
        list.add("Joao");
        list.add("Maria");
        list.add("Mira");
        list.add("Ana");
        list.add("Susuna");
        list.add("Eliane");
        list.add("Bob");
        System.out.println(list.size());

        for (String x : list) {
            System.out.println(x);
        }
        System.out.println("-----------------");
        list.removeIf(x -> x.charAt(0) == 'M'); //Remove apenas iniciais "M"
        for (String x : list) {
            System.out.println(x);

        }
        System.out.println("-------------------");
        System.out.println("Index of Bob: " + list.indexOf("Bob"));
    }
}