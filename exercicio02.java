import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] vetor = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite um número: ");
            vetor[i] = sc.nextDouble();
        }

        System.out.println("Ordem inversa:");
        for (int i = 9; i >= 0; i--) {
            System.out.println(vetor[i]);
        }

        sc.close();
    }
}