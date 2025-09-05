import java.util.Scanner;

public class Ati14 {
    public static void main(String[] args){
        
        Scanner teclado = new Scanner(System.in);
    
        int[] codigos = new int[10];
        double[] saldos = new double[10];

        // Leitura dos códigos e saldos das contas
        System.out.println("Cadastro das 10 contas bancárias:");
        for (int i = 0; i < 10; i++) {
            int codigo;
            boolean codigoValido;
            do {
                System.out.print("Digite o código da conta " + (i + 1) + ": ");
                codigo = teclado.nextInt();
                codigoValido = true;

                // Verifica se o código já existe
                for (int j = 0; j < i; j++) {
                    if (codigos[j] == codigo) {
                        System.out.println("Código já existe! Digite outro.");
                        codigoValido = false;
                        break;
                    }
                }
            } while (!codigoValido);

            codigos[i] = codigo;

            System.out.print("Digite o saldo da conta " + codigo + ": R$ ");
            saldos[i] = teclado.nextDouble();
        }

        int opcao;
        do {
            // Menu
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Efetuar depósito");
            System.out.println("2 - Efetuar saque");
            System.out.println("3 - Consultar ativo bancário");
            System.out.println("4 - Finalizar programa");
            System.out.print("Escolha uma opção: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 1: // Depósito
                    System.out.print("Digite o código da conta para depósito: ");
                    int codigoDeposito = teclado.nextInt();
                    int posDeposito = -1;
                    for (int i = 0; i < 10; i++) {
                        if (codigos[i] == codigoDeposito) {
                            posDeposito = i;
                            break;
                        }
                    }

                    if (posDeposito != -1) {
                        System.out.print("Digite o valor do depósito: R$ ");
                        double valorDeposito = teclado.nextDouble();
                        if (valorDeposito > 0) {
                            saldos[posDeposito] += valorDeposito;
                            System.out.println("Depósito realizado com sucesso!");
                        } else {
                            System.out.println("Valor inválido!");
                        }
                    } else {
                        System.out.println("Código de conta não encontrado!");
                    }
                    break;

                case 2: // Saque
                    System.out.print("Digite o código da conta para saque: ");
                    int codigoSaque = teclado.nextInt();
                    int posSaque = -1;
                    for (int i = 0; i < 10; i++) {
                        if (codigos[i] == codigoSaque) {
                            posSaque = i;
                            break;
                        }
                    }

                    if (posSaque != -1) {
                        System.out.print("Digite o valor do saque: R$ ");
                        double valorSaque = teclado.nextDouble();
                        if (valorSaque > 0 && valorSaque <= saldos[posSaque]) {
                            saldos[posSaque] -= valorSaque;
                            System.out.println("Saque realizado com sucesso!");
                        } else {
                            System.out.println("Saldo insuficiente ou valor inválido!");
                        }
                    } else {
                        System.out.println("Código de conta não encontrado!");
                    }
                    break;

                case 3: // Consultar ativo bancário
                    double ativo = 0;
                    for (double saldo : saldos) {
                        ativo += saldo;
                    }
                    System.out.printf("Ativo bancário total: R$ %.2f\n", ativo);
                    break;

                case 4: // Finalizar
                    System.out.println("Programa finalizado!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 4);
    }
}
