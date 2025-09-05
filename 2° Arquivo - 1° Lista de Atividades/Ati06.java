/*
6) Faça um programa que leia um número e calcule o fatorial desse número
*/

import java.util.Scanner;

public class Ati06 {
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);

        float num = 0;
        float cont = 0;

        System.out.print("Digite um número para saber o fatorial desse número: ");
        num = teclado.nextInt();

        cont = num-1;
        
        do {
            num = num*(cont);
            System.out.println(num);
            cont--;
        } while (cont > 0);

    }
}
