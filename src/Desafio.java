import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nome = "Neymar Junior";
        String tipoConta;
        double saldo = 1599.99;


        System.out.println("Conta corrente ou Poupança?");
        tipoConta = scanner.nextLine();

        if (tipoConta.equalsIgnoreCase("Conta Corrente")) {
            tipoConta = "Conta Corrente";
        } else if (tipoConta.equalsIgnoreCase("Poupança")) {
            tipoConta = "Poupança";
        } else {
            System.out.println("Opção inválida");
            return;
        }

        System.out.println("\n***********************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo da conta: " + tipoConta);
        System.out.println("Saldo atual: " + saldo);
        System.out.println("\n***********************");


        System.out.println("\nConta Aberta");

        System.out.println("\nDigite uma opção:");

        System.out.println("\n1 - Consultar saldos");
        System.out.println("2 - Transferir valor");
        System.out.println("3 - Receber valor");
        System.out.println("4 - Sair");


        int opcao = 0;

        while (opcao != 4) {

            opcao = scanner.nextInt();

            if (opcao == 1) {
                System.out.println("Saldo atual: R$" + saldo);

            } else if (opcao == 2) {
                System.out.println("Digite o valor para transferir:");
                double valor = scanner.nextDouble();

                if (valor > saldo) {
                    System.out.println("Saldo insuficiente para transferência");
                } else if (valor <= 0) {
                    System.out.println("Valor inválido");
                } else {
                    saldo -= valor;
                    System.out.println("Transferência realizada com sucesso!");
                    System.out.println("Novo saldo: " + saldo);
                }

            } else if (opcao == 3) {
                System.out.println("Digite o valor a receber:");
                double valor = scanner.nextDouble();

                if (valor <= 0) {
                    System.out.println("Valor inválido");
                } else {
                    saldo += valor;
                    System.out.println("Valor recebido com sucesso!");
                    System.out.println("Novo saldo: " + saldo);
                }

            } else if (opcao == 4) {
                System.out.println("Encerrando o programa...");

            } else {
                System.out.println("Opção inválida");
            }
        }



    }
    }

