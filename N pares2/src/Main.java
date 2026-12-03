import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int n, nPares;

        System.out.print("Quantos Numeros vai digitar: ");
        n = input.nextInt();

        int[] numeros = new int[n];

        for (int i=0; i<n; i++) {
            System.out.print("Digite um Numero: ");
            numeros[i] = input.nextInt();
        }
        nPares = 0;

        for(int i=0; i<n; i++) {
            if (numeros[i]%2==0) {
                System.out.println("NUMEROS PARES: " +  numeros[i]);
                /*
                proximo passo somar penas N pares
                 */
                //int soma = numeros[i] + numeros[i];
               // System.out.println("A soma dos numeros pares: " + soma);
                nPares++;
            }
        }
        System.out.println("QUANTIDADE DE PARES: " + nPares);
        input.close();
    }
}