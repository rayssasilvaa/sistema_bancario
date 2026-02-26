import java.util.Scanner;

public class Menu {
    public void iniciar(Conta conta) {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=====MENU=====");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver dados");
            System.out.println("4 - Sair");

            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Valor para depositar: ");
                    double deposito = input.nextDouble();
                    conta.depositar(deposito);

                    System.out.println("Deposito realizado");
                    break;
                case 2:
                    System.out.println("Valor para sacar: ");
                    double sacar = input.nextDouble();

                    boolean sucesso = conta.sacar(sacar);

                    if (sucesso) {
                        System.out.println("Saque realizado!");
                    } else {
                        System.out.println("Saldo insuficiente!");
                    }
                    break;
                case 3:
                    conta.exibirDados();
                    break;
                case 4:
                    System.out.println("Encerrando sistema...");

                default:
                    System.out.println("Opção inválida");
            }

        } while (opcao != 4);
    }
}
