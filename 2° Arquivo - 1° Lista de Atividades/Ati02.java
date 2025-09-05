/*
2) Sabe-se que o quilowatt de energia custa 1% do salário mínimo. 
Faça um programa que recebe o valor do salário mínimo 
e a quantidade de quilowatts consumida por uma
residência, calcule e mostre:
• o valor de cada quilowatt;
• o valor a ser pago por essa residência;
*/

import java.util.Scanner;
public class Ati02{
        public static void main(String[] args){

            Scanner teclado = new Scanner(System.in);

            System.out.print("Digite o seu salário mínimo: ");
            float salario_minimo = teclado.nextInt();
            System.out.println("Seu Salario Mínimo: " + salario_minimo);

            System.out.print("Digite a quantidade de quilowatts que sua residência consome: ");
            float quant_quilowatt = teclado.nextInt();
            System.out.println("Quantidade de quilowatts consumida: " + quant_quilowatt);  
            
            float valor_quilowatt = (salario_minimo * 1)/100;
            System.out.println("Valor de cada quilowatt: " + valor_quilowatt);

            float valor_pagar = salario_minimo - (quant_quilowatt * valor_quilowatt);
            System.out.println("Valor a ser pago por Fábio Pinheiro: " + valor_quilowatt);
        }
}

