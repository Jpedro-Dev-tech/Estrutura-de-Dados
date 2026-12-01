import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        String[] nomes = new String[10];
        String[] emails = new String[10];
        int n;
        System.out.print("Quantos quartos serão alugados? ");
        n = scanner.nextInt();

        for (int i=0; i<n; i++) {
            System.out.println("Aluguel: " + "#" + (i+1));
            scanner.nextLine();
            System.out.println("Name: ");
            String nome = scanner.next();
            System.out.println("Email: ");
            String email = scanner.next();
            System.out.println("Room: ");
            int quarto = scanner.nextInt();

            nomes[quarto -1] = nome;
            emails[quarto - 1] = email;

        }
        int ocupado = 0;
        for (int i=0; i < 10; i++) {
            if (nomes[i] != null){
                System.out.println((i+1) + "Quartos ocupados: " + nomes[i] + "," + emails[i]);
            }
        }
        scanner.close();
    }
}