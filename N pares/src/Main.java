import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int num, qtdpares;
        System.out.print("Quantos numeros vai digitar? ");
        num = sc.nextInt();

        int[] numeros = new int[num];

        for (int i=0; i<num; i++){
            System.out.print("Digite um Numero: ");
            numeros[i] = sc.nextInt();
        }


        qtdpares = 0;
       for (int i=0; i<num; i++){
           if (numeros[i] %2 == 0){
               System.out.println("NUMEROS PARES: " + numeros[i]);
               qtdpares++;
           }
       }
        System.out.print("Quantidade de Pares: " + qtdpares);
       sc.close();
    }
}