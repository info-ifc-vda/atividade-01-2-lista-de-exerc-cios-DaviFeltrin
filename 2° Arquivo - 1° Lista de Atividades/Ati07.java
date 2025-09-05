/*
7) Faça um programa que leia dois números e apresente o fatorial de todos os números
 que estejam dentro do intervalo definido pelos números que foram lidos
*/

import java.util.Scanner;

public class Ati07 {
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);
        
        // Leitura dos números
        System.out.print("Digite o primeiro número: ");
        int num1 = teclado.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = teclado.nextInt();

        // Garantindo que o menor número venha primeiro
        int inicio = Math.min(num1, num2);
        int fim = Math.max(num1, num2);

        // Exibindo fatoriais do intervalo
        System.out.println("\nFatoriais no intervalo de " + inicio + " até " + fim + ":");
        for (int i = inicio; i <= fim; i++) {
            int fatorial = 1; // variável para armazenar o fatorial
            for (int j = 1; j <= i; j++) {
                fatorial *= j;
            }
            System.out.println(i + "! = " + fatorial);
        }

    }
}
