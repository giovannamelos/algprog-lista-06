import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] vetor = new char[10];
        int consoantes = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite um caractere: ");
            vetor[i] = sc.next().charAt(0);

            if ("aeiouAEIOU".indexOf(vetor[i]) == -1) {
                consoantes++;
            }
        }

        System.out.println("Consoantes:");
        for (char c : vetor) {
            if ("aeiouAEIOU".indexOf(c) == -1) {
                System.out.println(c);
            }
        }

        System.out.println("Total de consoantes: " + consoantes);

        sc.close();
    }
}