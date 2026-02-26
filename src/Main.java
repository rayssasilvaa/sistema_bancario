import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("======ESCOLHA UM TIPO DE CONTA=====");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");
        int tipo = input.nextInt();
        input.nextLine();

        System.out.println("Nome do titular: ");
        String nome = input.nextLine();


        System.out.println("Número da conta: ");
        int numero = input.nextInt();

        Conta conta;

        if (tipo == 1) {
            conta = new ContaCorrente(nome, numero);
            System.out.println("Conta Corrente criada com sucesso!");
        } else {
            conta = new ContaPoupanca(nome, numero);
            System.out.println("Conta poupança criada com sucesso!");
        }

        Menu menu = new Menu();
        menu.iniciar(conta);

        input.close();
    }
}
