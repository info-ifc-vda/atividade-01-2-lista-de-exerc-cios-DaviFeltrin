import java.util.Scanner;

public class Ati09 {
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);

         // Leitura do número
        System.out.print("Digite um número inteiro: ");
        int numero = teclado.nextInt();

        boolean primo = true;

        if (numero <= 1) {
            primo = false; // números <= 1 não são primos
        } else {
            for (int i = 2; i <= Math.sqrt(numero); i++) {
                if (numero % i == 0) {
                    primo = false;
                    break;
                }
            }
        }

        // Resultado
        if (primo) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");
        }
    }
}
