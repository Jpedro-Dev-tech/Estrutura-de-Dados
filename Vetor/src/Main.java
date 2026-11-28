import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);
        int n = sc.nextInt();
        double[] vector = new double[n];

        for (int i=0; i<n; i++) {
            vector[i] = sc.nextDouble();
        }
        double soma = 0.0;
        for (int j=0; j<n; j++){
            soma += vector[j];
        }
        double avg = soma / n;

        System.out.printf("AVERAGE HEIGHT: %.2f%n" + avg);
        sc.close();
    }
}