import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Quantos numeros voce vai digitar? ");
        n = scanner.nextInt();

        int [] num = new int[n];

        for (int i=0; i<n; i++) {
            System.out.println("Digite um numero: ");
            num[i] = scanner.nextInt();
        }
        System.out.println("Numeros negativos: " );
        for (int i=0; i<n; i++) {
           if (num[i] < 0) {
               System.out.println(num[i]);
           }
        }
        scanner.close();
    }
}