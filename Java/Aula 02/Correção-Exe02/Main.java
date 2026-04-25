import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int qtdProdutos;

        String [] nomeProduto;
        int [] qtdProduto;
        double [] valorProduto;
        double [] valorEstoque;

        double valorTotalEstoque;
        int produtoMaiorValor, produtoMenorValor;

        int qtdEstoqueMinimo = 5;
        int qtdProdutoZerado = 0;
        int qtdProdutoEstoqueBaixo = 0;

        do
        {
            System.out.println("Digite a quantidade de produtos que será cadastrada: ");
            qtdProdutos = teclado.nextInt();
        }
        while (qtdProdutos <= 0);

        nomeProduto = new String[qtdProdutos];
        qtdProduto = new int[qtdProdutos];
        valorProduto = new double[qtdProdutos];
        valorEstoque = new double[qtdProdutos];

        for (int i = 0; i < qtdProdutos; i++)
        {
            teclado.nextLine();

            do
            {
                System.out.println("Digite o nome do produto" + (i+1) + ": ");
                nomeProduto[i] = teclado.nextLine();
            }
            while (nomeProduto[i].isEmpty());

            do
            {
                System.out.println("Digite a quantidade do produto " + (i + 1) + ": ");
                qtdProduto[i] = Integer.parseInt(teclado.nextLine());
            }
            while (qtdProduto[i] < 0);

            do
            {
                System.out.println("Digite o valor do produto " + (i+1) + ": ");
                valorProduto[i] = Double.parseDouble(teclado.nextLine());
            }
            while (valorProduto[i] <= 0);

        }

        valorTotalEstoque = 0;
        produtoMaiorValor = 0;
        produtoMenorValor = 0;

        for (int i = 0; i < qtdProdutos; i++)
        {
            valorEstoque[i] = qtdProduto[i] * valorProduto[i];
            valorTotalEstoque += valorEstoque[i];

            System.out.println("Produto: " + nomeProduto[i]);
            System.out.println("Quantidade: " + qtdProduto[i]);
            System.out.printf("Preço unitário: %.2f%n", valorProduto[i]);
            System.out.printf("Valor em estoque:  %.2f%n", valorEstoque[i]);
            System.out.println();
        }

        for (int i = 0; i < qtdProdutos; i++)
        {
            if (valorEstoque[i] > valorEstoque[produtoMaiorValor])
            {
                produtoMaiorValor = i;
            }

            if(valorEstoque[i] < valorEstoque[produtoMenorValor])
            {
                produtoMenorValor = i;
            }

            if(qtdProduto[i] == 0)
            {
                qtdProdutoZerado++;
            }

            if(qtdProduto[i] < qtdEstoqueMinimo)
            {
                qtdProdutoEstoqueBaixo++;
            }
        }

        System.out.printf("Valor total geral do estoque: %.2f%n", valorTotalEstoque);
        System.out.println("Produto com maior valor em estoque: " + nomeProduto[produtoMaiorValor]);
        System.out.println("Produto com menor valor em estoque: " + nomeProduto[produtoMenorValor]);
        System.out.println("Produto com estoque zerado: " + qtdProdutoZerado);
        System.out.println("Produto com estoque baixo: " + qtdProdutoEstoqueBaixo);
    }
}