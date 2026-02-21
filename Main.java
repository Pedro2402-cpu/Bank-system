import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria();

        ArrayList<String> funcoes = new ArrayList<>();
        funcoes.add("1) Depositar");
        funcoes.add("2) Sacar");
        funcoes.add("3) Mostrar saldo");
        funcoes.add("0) Sair");

        System.out.println("Titular:");
        conta.titular = scanner.nextLine();

        System.out.println("Saldo inicial:");
        conta.saldo = scanner.nextDouble();
        scanner.nextLine(); // limpa buffer

        boolean rodando = true;

        while (rodando) {
            System.out.println("\nEscolha uma dessas funções:");
            for (String f : funcoes) {
                System.out.println(f);
            }

            int escolha = scanner.nextInt();
            scanner.nextLine(); // limpa buffer

            switch (escolha) {
                case 1:
                    System.out.println("Quanto quer depositar?");
                    double deposito = scanner.nextDouble();
                    scanner.nextLine();
                    conta.depositar(deposito);
                    break;

                case 2:
                    System.out.println("Quanto quer sacar?");
                    double saque = scanner.nextDouble();
                    scanner.nextLine();
                    conta.sacar(saque);
                    break;

                case 3:
                    conta.mostrarSaldo();
                    break;

                case 0:
                    rodando = false;
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }

        scanner.close();
    }
}
