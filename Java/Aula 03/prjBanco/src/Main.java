import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double valor;

        ContaBancaria minhaConta = new ContaBancaria();

        System.out.println("Digite o nome do titular da conta:");
        minhaConta.titular = teclado.nextLine();

        System.out.println("Digite o saldo da conta");
        minhaConta.saldo = teclado.nextDouble();

        teclado.nextLine();

        minhaConta.exibirSaldo();

        System.out.println("Informe o valor do deposito: ");
        valor = teclado.nextDouble();

        minhaConta.depositar(valor);

        System.out.println("Informe o valor do saque: ");
        valor = teclado.nextDouble();

        minhaConta.sacar(valor);

    }
}