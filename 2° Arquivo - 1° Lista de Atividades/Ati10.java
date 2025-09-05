import java.util.Scanner;

public class Ati10 {
    public static void main(String[] args){
        
        Scanner teclado = new Scanner(System.in);
    
        int quantidadePrimos = 0;

        // Loop para receber 10 números
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = teclado.nextInt();

            // Verificação se é primo
            boolean primo = true;
            if (numero <= 1) {
                primo = false; // 0, 1 e negativos não são primos
            } else {
                for (int j = 2; j <= Math.sqrt(numero); j++) {
                    if (numero % j == 0) {
                        primo = false;
                        break;
                    }
                }
            }

            if (primo) {
                quantidadePrimos++;
            }
        }

        // Resultado final
        System.out.println("\nQuantidade de números primos digitados: " + quantidadePrimos);
    }
}
