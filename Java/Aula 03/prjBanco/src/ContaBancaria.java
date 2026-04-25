public class ContaBancaria {
    String titular;
    double saldo;

    public void exibirSaldo()
    {
        System.out.printf("Saldo: R$ %.2f%n", saldo );
    }

    public void depositar(double valor)
    {
        saldo += valor; //saldo = saldo + valor;
        System.out.printf("Valor depositado: R$ %.2f%n ", valor);
        System.out.printf("Saldo: %.2f%n", saldo);
    }

    public void sacar(double valor)
    {
        if (saldo > valor)
        {
            saldo -= valor;
            System.out.printf("Valor do saque: R$ %.2f%n ", valor);
            System.out.printf("Saldo: %.2f%n", saldo);
        }
        else
        {
            System.out.println("Saldo insuficiente!");
        }
    }
}
