import java.util.Scanner;

public class Ati08 {
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);

        // Leitura dos valores
        System.out.print("Digite o valor da compra: R$ ");
        double valorCompra = teclado.nextDouble();

        System.out.print("Digite o valor pago: R$ ");
        double valorPago = teclado.nextDouble();

        // Calculando o troco
        double troco = valorPago - valorCompra;

        if (troco < 0) {
            System.out.println("\nValor pago insuficiente!");
        } else if (troco == 0) {
            System.out.println("\nNão há troco.");
        } else {
            System.out.printf("\nTroco: R$ %.2f\n", troco);

            // Convertendo para centavos (para evitar problemas com casas decimais)
            int centavos = (int) Math.round(troco * 100);

            // Cédulas e moedas disponíveis no Brasil
            int[] cedulas = {20000, 10000, 5000, 2000, 1000, 500, 200}; // em centavos
            int[] moedas = {100, 50, 25, 10, 5, 1}; // em centavos

            System.out.println("\nDistribuição do troco:");

            // Cédulas
            for (int cedula : cedulas) {
                int qtd = centavos / cedula;
                if (qtd > 0) {
                    System.out.println(qtd + " nota(s) de R$ " + (cedula / 100));
                    centavos %= cedula;
                }
            }

            // Moedas
            for (int moeda : moedas) {
                int qtd = centavos / moeda;
                if (qtd > 0) {
                    System.out.println(qtd + " moeda(s) de R$ " + String.format("%.2f", moeda / 100.0));
                    centavos %= moeda;
                }
            }
        }
    }
}
