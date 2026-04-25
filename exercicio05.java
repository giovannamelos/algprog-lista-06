import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[20];
        int[] pares = new int[20];
        int[] impares = new int[20];

        int p = 0, im = 0;

        for (int i = 0; i < 20; i++) {
            System.out.print("Digite um número: ");
            vetor[i] = sc.nextInt();

            if (vetor[i] % 2 == 0) {
                pares[p++] = vetor[i];
            } else {
                impares[im++] = vetor[i];
            }
        }

        System.out.println("Vetor original:");
        for (int n : vetor) System.out.println(n);

        System.out.println("Pares:");
        for (int i = 0; i < p; i++) System.out.println(pares[i]);

        System.out.println("Ímpares:");
        for (int i = 0; i < im; i++) System.out.println(impares[i]);

        sc.close();
    }
}