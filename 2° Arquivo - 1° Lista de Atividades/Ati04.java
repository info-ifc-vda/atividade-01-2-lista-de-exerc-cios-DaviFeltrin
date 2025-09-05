/*
4) Faça um programa que receba
• O código do produto comprado;
• A quantidade comprada do produto
Calcule e mostre:
• O preço unitário do produto comprado, seguindo a Tabela I;
• O preço total da nota;
• O valor do desconto, seguindo a Tabela II e aplicado sobre o preço total da nota;
• O preço final da nota depois do desconto.

Tabela I
Código Preço
1 a 10 ---R$ 10,00
11 a 20 ---R$ 15,00
21 a 30 --- R$ 20,00
31 a 40 --- R$ 40,00

Tabela II
Preço Total da Nota ---------- % de Desconto
Até R$ 250,00                  5%
Entre R250, 00eR 500,00        10%
Acima de R$ 500,00             15%

*/

import java.util.Scanner;

public class Ati04{
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);

        float preco_total = 0;
        float desconto = 0;
        float preco_desconto = 0;

        System.out.print("Digite o código do produto(1-40): ");
        int codigo = teclado.nextInt();

        System.out.print("Digite a quantidade de produtos que você deseja: ");
        int produtos = teclado.nextInt();

        if(codigo >= 1 && codigo <= 10){
            System.out.println("Preço unitário: R$10.0");
            preco_total = (produtos * 10);
            System.out.println("Preço total da nota: R$" + preco_total);
            if(preco_total <= 250){
                desconto = ((preco_total*5)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com o desconto: R$" + preco_desconto);
            }else if(preco_total > 250 || preco_total < 500){
                desconto = ((preco_total*10)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com odesconto: R$" + preco_desconto);
            }else if(preco_total > 500){
                desconto = ((preco_total*15)/100);
                preco_desconto = (preco_total - desconto);
                System.out.print("Preço com o desconto: R$" + preco_desconto);
            }
            
        }else if(codigo >= 11 && codigo <= 20){
            System.out.println("Preço unitário: R$15.0");
            preco_total = (produtos * 15);
            System.out.println("Preço total da nota: R$" + preco_total);
            if(preco_total <= 250){
                desconto = ((preco_total*5)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com o desconto: R$" + preco_desconto);
            }else if(preco_total > 250 || preco_total < 500){
                desconto = ((preco_total*10)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com o desconto: R$" + preco_desconto);
            }else if(preco_total > 500){
                desconto = ((preco_total*15)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com o desconto: R$" + preco_desconto);
            }

        }else if(codigo >= 21 && codigo <= 30){
            System.out.println("Preço unitário: R$20.0");
            preco_total = (produtos * 20);
            System.out.println("Preço total da nota: R$" + preco_total);
            if(preco_total <= 250){
                desconto = ((preco_total*5)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com odesconto: R$" + preco_desconto);
            }else if(preco_total > 250 || preco_total < 500){
                desconto = ((preco_total*10)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com odesconto: R$" + preco_desconto);
            }else if(preco_total > 500){
                desconto = ((preco_total*15)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com o desconto: R$" + preco_desconto);
            }

        }else if(codigo >= 31 && codigo <= 40){
            System.out.println("Preço unitário: R$40.0");
            preco_total = (produtos * 40);
            System.out.println("Preço total da nota: R$" + preco_total);
            if(preco_total <= 250){
                desconto = ((preco_total*5)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com o desconto: R$" + preco_desconto);
            }else if(preco_total > 250 || preco_total < 500){
                desconto = ((preco_total*10)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com o desconto: R$" + preco_desconto);
            }else if(preco_total > 500){
                desconto = ((preco_total*15)/100);
                preco_desconto = (preco_total - desconto);
                System.out.println("Preço com o desconto: R$" + preco_desconto);
            }
        }

        
    }
}