import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] medias = new double[10];
        int aprovados = 0;

        for (int i = 0; i < 10; i++) {
            double soma = 0;

            for (int j = 0; j < 4; j++) {
                System.out.print("Nota do aluno " + (i+1) + ": ");
                soma += sc.nextDouble();
            }

            medias[i] = soma / 4;

            if (medias[i] >= 7) {
                aprovados++;
            }
        }

        System.out.println("Alunos com média >= 7: " + aprovados);

        sc.close();
    }
}