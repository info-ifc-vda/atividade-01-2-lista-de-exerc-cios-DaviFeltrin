import java.util.Scanner;

public class Ati12 {
    public static void main(String[] args){
        
        Scanner teclado = new Scanner(System.in);
    
        int[] vetor1 = new int[10];
        int[] vetor2 = new int[10];
        int[] naoComuns = new int[20]; // no máximo 20 valores exclusivos
        int tamanho = 0; // quantos valores já foram adicionados

        // Entrada do primeiro vetor
        System.out.println("Digite 10 números para o primeiro vetor:");
        for (int i = 0; i < 10; i++) {
            vetor1[i] = teclado.nextInt();
        }

        // Entrada do segundo vetor
        System.out.println("Digite 10 números para o segundo vetor:");
        for (int i = 0; i < 10; i++) {
            vetor2[i] = teclado.nextInt();
        }

        // Verifica elementos do vetor1 que não estão no vetor2
        for (int i = 0; i < 10; i++) {
            boolean encontrado = false;
            for (int j = 0; j < 10; j++) {
                if (vetor1[i] == vetor2[j]) {
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                boolean repetido = false;
                for (int k = 0; k < tamanho; k++) {
                    if (naoComuns[k] == vetor1[i]) {
                        repetido = true;
                        break;
                    }
                }
                if (!repetido) {
                    naoComuns[tamanho] = vetor1[i];
                    tamanho++;
                }
            }
        }

        // Verifica elementos do vetor2 que não estão no vetor1
        for (int i = 0; i < 10; i++) {
            boolean encontrado = false;
            for (int j = 0; j < 10; j++) {
                if (vetor2[i] == vetor1[j]) {
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                boolean repetido = false;
                for (int k = 0; k < tamanho; k++) {
                    if (naoComuns[k] == vetor2[i]) {
                        repetido = true;
                        break;
                    }
                }
                if (!repetido) {
                    naoComuns[tamanho] = vetor2[i];
                    tamanho++;
                }
            }
        }

        // Imprime o resultado
        System.out.println("\nVetor dos números não comuns:");
        if (tamanho == 0) {
            System.out.println("Não há números exclusivos nos vetores.");
        } else {
            for (int i = 0; i < tamanho; i++) {
                System.out.print(naoComuns[i] + " ");
            }
            System.out.println();
        }
    }
}
