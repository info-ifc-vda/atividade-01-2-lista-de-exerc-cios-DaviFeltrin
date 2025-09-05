import java.util.Scanner;

public class Ati11 {
    public static void main(String[] args){
        
        Scanner teclado = new Scanner(System.in);
    
        int contadorLinhas = 0; // conta quantas linhas já foram impressas

        while (true) {
            System.out.print("Digite um número (0 ou negativo para sair): ");
            int numero = teclado.nextInt();

            if (numero <= 0) {
                System.out.println("\nPrograma finalizado!");
                break;
            }

            // imprime o cabeçalho a cada 20 linhas
            if (contadorLinhas % 20 == 0) {
                System.out.printf("\n%-10s %-15s %-15s\n", "Valor", "Cubo", "Raiz Quadrada");
                System.out.println("---------------------------------------------");
            }

            // cálculos
            int cubo = numero * numero * numero;
            double raiz = Math.sqrt(numero);

            // imprime a linha formatada
            System.out.printf("%-10d %-15d %-15.4f\n", numero, cubo, raiz);

            contadorLinhas++;
        }
    }
}
