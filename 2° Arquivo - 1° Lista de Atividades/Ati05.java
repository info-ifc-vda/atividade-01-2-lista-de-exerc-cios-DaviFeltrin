/*
5) Em um campeonato de futebol existem cinco times e cada um possui 11 jogadores.
Faça um programa que receba a idade, o peso e a altura de cada um dos jogadores,
calcule e mostre:

• a quantidade de jogadores com idade inferior a 18 anos;
• a média das idades dos jogadores de cada time;
• a média das alturas de todos os jogadores do campeonato;
• a porcentagem de jogadores com mais de 80kg entre todos os jogadores do campeonato.
*/

import java.util.Scanner;

public class Ati05{
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);

        int[] idade = new int[12];
        float[] peso = new float[12];
        float[] altura = new float[12];

        float media_idade = 0;
        float media_altura = 0;

        int cont = 0;

        float cont_peso = 0;
        float porcentagem_peso;

        for(int i = 1; i < 12; i++){

            System.out.print("Digite a idade do " + i + "° jogador: ");
            idade[i] = teclado.nextInt();

            System.out.print("Digite o peso do " + i + "° jogador: ");
            peso[i] = teclado.nextInt();

            System.out.print("Digite a altura do " + i + "° jogador: ");
            altura[i] = teclado.nextInt();
        }

        for(int i = 1; i < 12; i++){
            if(idade[i] < 18){
                cont++;
            }
        }

        System.out.println("Existem " + cont + " jogadores com idades inferiores a 18");

        for(int i = 1; i < 12; i++){
            media_idade += idade[i];
        }

        media_idade = (media_idade/12);
        System.out.println("A média das idades de todos os jogadores é: " + media_idade);

        for(int i = 1; i < 12; i++){
            media_altura += altura[i];
        }

        media_altura = (media_altura/12);
        System.out.println("A média das alturas de todos os jogadores é: " + media_altura);

        for(int i = 1; i < 12; i++){
            if(peso[i] > 80){
                cont_peso++;
            }
        }

        porcentagem_peso = (cont_peso*100)/10;
        System.out.println("A porcentagem dos jogadores com mais de 80kg é: " + porcentagem_peso);

    }
}