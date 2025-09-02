import java.util.Scanner;

public class matriz {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira a quantidade de linhas da matriz:");
        int linhas = scanner.nextInt();

        System.out.println("Insira a quantidade de colunas da matriz:");
        int colunas = scanner.nextInt();

        int[][] matriz = new int[linhas][colunas];

        int soma = 0;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        // Leitura dos valores da matriz
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print("Insira o valor para matriz[" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
                int valor = matriz[i][j];

                // Atualiza soma, maior e menor
                soma += valor;
                if (valor > maior) {
                    maior = valor;
                }
                if (valor < menor) {
                    menor = valor;
                }
            }
        }

        double media = (double) soma / (linhas * colunas);

        // Exibe matriz formatada
        System.out.println("\nMatriz:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Exibe gráfico com #
        System.out.println("Gráfico com '#':");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print(matriz[i][j] + ": ");
                for (int k = 0; k < matriz[i][j]; k++) {
                    System.out.print("#");
                }
                System.out.println();
            }
        }

        // Resultados
        System.out.println("\nMaior valor da matriz: " + maior);
        System.out.println("Menor valor da matriz: " + menor);
        System.out.println("Soma de todos os valores: " + soma);
        System.out.printf("Média dos valores: ", media);

        scanner.close();
    }
}
