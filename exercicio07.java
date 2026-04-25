import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vetor = new int[5];
        int soma = 0;
        int mult = 1;

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite um número: ");
            vetor[i] = sc.nextInt();

            soma += vetor[i];
            mult *= vetor[i];
        }

        System.out.println("Números:");
        for (int n : vetor) System.out.println(n);

        System.out.println("Soma: " + soma);
        System.out.println("Multiplicação: " + mult);

        sc.close();
    }
}