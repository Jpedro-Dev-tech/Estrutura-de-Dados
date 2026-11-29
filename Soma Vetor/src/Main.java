import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        double soma = 0;
        double media;
        System.out.print("Quantos numeros voce vai digitar? ");
        n = sc.nextInt();
        int[] vect = new int[n];

        for (int i=0; i<n; i++){
            IO.print("Digite um numero: ");
            vect[i] = sc.nextInt();
        }
        IO.print("VALORES: ");
        for (int i=0; i<n; i++) {
            IO.print(vect[i]+ ", ");
           soma = soma + vect[i];
        }
        media = soma / n;
        IO.println();
        IO.println("SOMA: " + soma);
        IO.println("MEDIA: " + media);
    }
}