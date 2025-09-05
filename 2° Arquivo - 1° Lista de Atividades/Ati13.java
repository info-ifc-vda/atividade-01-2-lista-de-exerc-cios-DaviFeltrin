import java.util.Scanner;

public class Ati13 {
    public static void main(String[] args){
        
        Scanner teclado = new Scanner(System.in);
    
        int[] vetor1 = new int[10];
        int[] vetor2 = new int[5];

        // Entrada do primeiro vetor
        System.out.println("Digite 10 números inteiros para o primeiro vetor:");
        for (int i = 0; i < 10; i++) {
            vetor1[i] = teclado.nextInt();
        }

        // Entrada do segundo vetor
        System.out.println("Digite 5 números inteiros para o segundo vetor:");
        for (int i = 0; i < 5; i++) {
            vetor2[i] = teclado.nextInt();
        }

        // Conta quantos números pares e ímpares existem em vetor1
        int countPares = 0;
        int countImpares = 0;
        for (int num : vetor1) {
            if (num % 2 == 0) countPares++;
            else countImpares++;
        }

        int[] resultadoSoma = new int[countPares];
        int[] resultadoDivisores = new int[countImpares];

        int indexPar = 0;
        int indexImpar = 0;

        for (int num1 : vetor1) {
            if (num1 % 2 == 0) { // número par
                int soma = num1;
                for (int num2 : vetor2) {
                    soma += num2;
                }
                resultadoSoma[indexPar] = soma;
                indexPar++;
            } else { // número ímpar
                int divisores = 0;
                for (int num2 : vetor2) {
                    if (num2 != 0 && num1 % num2 == 0) { // verifica se é divisor
                        divisores++;
                    }
                }
                resultadoDivisores[indexImpar] = divisores;
                indexImpar++;
            }
        }

        // Exibe os resultados
        System.out.println("\nPrimeiro vetor resultante (soma dos pares + vetor2):");
        for (int num : resultadoSoma) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("\nSegundo vetor resultante (quantidade de divisores para ímpares):");
        for (int num : resultadoDivisores) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
