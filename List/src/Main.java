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
        System.out.println(list.size());

        for (String x : list) {
            System.out.println(x);
        }
        System.out.println("-----------------");
        list.removeIf(x -> x.charAt(0) == 'M');
        for (String x : list) {
            System.out.println(x);

        }
    }
}