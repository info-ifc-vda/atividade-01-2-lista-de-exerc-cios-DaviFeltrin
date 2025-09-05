/*
1)
Faça um programa que recebe o número de horas trabalhadas, e o valor da hora trabalhada. 
Calcule e mostre o salário a receber seguindo estas regras:
• o salário bruto equivale ao número de horas trabalhadas multiplicado pelo valor da
hora trabalhada;
• o imposto equivale a 30% do salário bruto;
• o salário a receber equivale ao salário bruto menos o imposto.
*/
import java.util.Scanner;
public class Ati01{
        public static void main(String[] args){

            Scanner teclado = new Scanner(System.in);

            System.out.print("Digite o seu nome: ");
            String nome = teclado.nextLine();
            System.out.println("Seu nome: " + nome);

            System.out.print("Digite a quantidade de horas que você trabalhou: ");
            int horas = teclado.nextInt();
            System.out.println("Horas trabalhadas: " + horas);  
            
            System.out.print("Digite o valor de uma hora trabalhada: ");
            float valor_horas = teclado.nextFloat();
            System.out.println("Valor de uma hora trabalhada: " + valor_horas);

            float salario_bruto = (horas*valor_horas);
            System.out.println("Salario Bruto: " + salario_bruto);

            float imposto = (salario_bruto*30)/100;

            float salario_receber = (salario_bruto - imposto);

            System.out.println("Salario a receber: " + salario_receber);
        }
}

