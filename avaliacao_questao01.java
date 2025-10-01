package avaliacao09;

import java.util.Scanner;

public class avaliacao_questao01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];
        double mediaFinal;

        // Recebendo as 8 notas do aluno
        System.out.println("Digite as 8 notas do aluno");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Calculando notas
        mediaFinal=(notas[0] + notas[1] + notas[2] + notas[3] + notas[4] + notas[5] + notas[6] + notas[7])/8;
        System.out.println("\nMédia Final: " + mediaFinal);
    }
}
