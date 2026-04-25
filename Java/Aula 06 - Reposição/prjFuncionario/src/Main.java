import java.util.Scanner;

public class Main {

    public static Funcionario [] vetorFuncionario = new Funcionario[10];
    public static int indiceFuncionarioAtual = 0;
    public static Scanner teclado = new Scanner(System.in);

    public static void inserirNomeFuncionario()
    {
        String nome;

        System.out.println("Digite o nome do funcionário: ");
        nome = teclado.nextLine();

        Funcionario funcionario = new Funcionario(nome);

        vetorFuncionario[indiceFuncionarioAtual] = funcionario;

        if(indiceFuncionarioAtual < 9) {
            indiceFuncionarioAtual++;
        }
        else {
            System.out.println("Limite de funcionários cadastrados atingido!");
        }
    }

    public static void inserirFuncionario()
    {
        String nome;
        double salario;
        String cargo;

        System.out.println("Digite o nome do funcionário: ");
        nome = teclado.nextLine();

        System.out.println("Digite o salário do funcionário: ");
        salario = teclado.nextDouble();

        teclado.nextLine();

        System.out.println("Digite o cargo do funcionário: ");
        cargo = teclado.nextLine();

        Funcionario funcionario = new Funcionario(nome, salario, cargo);

        vetorFuncionario[indiceFuncionarioAtual] = funcionario;

        if(indiceFuncionarioAtual < 9) {
            indiceFuncionarioAtual++;
        }
        else {
            System.out.println("Limite de funcionários cadastrados atingido!");
        }
    }

    public static void aumentarSalarioFuncionario(int i)
    {
        if(i < 0 || i >= indiceFuncionarioAtual)
        {
            System.out.println("Índice inválido!");
        }
        else {
            System.out.println("Digite a porcentagem do aumento:");
            double porcentagem = teclado.nextDouble();
            teclado.nextLine();

            vetorFuncionario[i].aumentarSalario(porcentagem);
        }
    }

    public static void alterarFuncionario(int i)
    {
        if(i < 0 || i >= indiceFuncionarioAtual)
        {
            System.out.println("Índice inválido!");
        }
        else {


            String nome;
            double salario;
            String cargo;

            System.out.println("Digite o novo nome do funcionário: ");
            nome = teclado.nextLine();

            System.out.println("Digite o novo salário do funcionário: ");
            salario = teclado.nextDouble();

            teclado.nextLine();

            System.out.println("Digite o novo cargo do funcionário: ");
            cargo = teclado.nextLine();

            vetorFuncionario[i].setNome(nome);
            vetorFuncionario[i].setCargo(cargo);
            vetorFuncionario[i].setSalario(salario);
        }

    }


    public static void exibirFuncionarios()
    {
        if(indiceFuncionarioAtual <= 0 )
        {
            System.out.println("Não existe nenhum funcionário cadastrado!");
        }
        else {
            for (int i = 0; i < indiceFuncionarioAtual; i++) {
                System.out.println();
                System.out.println("Cargo - Nome - Salário");

                System.out.print(vetorFuncionario[i].getCargo() + ": " + vetorFuncionario[i].getNome());
                System.out.printf(" R$ %.2f%n", vetorFuncionario[i].getSalario());
            }
        }
    }

    public static void exibirFuncionario(int i)
    {
        if(indiceFuncionarioAtual <= 0 )
        {
            System.out.println("Não existe nenhum funcionário cadastrado!");
        }
        else if(i < 0 || i >= indiceFuncionarioAtual) {
            System.out.println("Índice inválido!");
        }
        else {

            System.out.println();
            System.out.println("Cargo - Nome - Salário");

            System.out.print(vetorFuncionario[i].getCargo() + ": " + vetorFuncionario[i].getNome());
            System.out.printf(" R$ %.2f%n", vetorFuncionario[i].getSalario());

        }
    }



    public static void main(String[] args) {

        int opcao, i;

        do {
            System.out.println();
            System.out.println("Selecione a opção desejada: ");
            System.out.println();
            System.out.println("1 - Inserir funcionário - Nome ");
            System.out.println("2 - Inserir funcionário");
            System.out.println("3 - Aumentar salário do funcionário");
            System.out.println("4 - Alterar dados do Funcionário");
            System.out.println("5 - Exibir funcionário");
            System.out.println("6 - Exibir todos os funcionários");
            System.out.println("7 - Sair");

            opcao = teclado.nextInt();

            teclado.nextLine();

            switch (opcao)
            {
                case 1:
                    System.out.println("1 - Inserir funcionário - Nome");
                    System.out.println();
                    inserirNomeFuncionario();
                    break;
                case 2:
                    System.out.println("2 - Inserir funcionário");
                    System.out.println();
                    inserirFuncionario();
                    break;
                case 3:
                    System.out.println("3 - Aumentar salário do funcionário");
                    System.out.println();
                    System.out.println("Digite o índice para exibir as informações do funcionário ");
                    i = teclado.nextInt();
                    aumentarSalarioFuncionario(i);
                    teclado.nextLine();
                    break;
                case 4:
                    System.out.println("4 - Alterar dados do Funcionário");
                    System.out.println();
                    System.out.println("Digite o índice para exibir as informações do funcionário ");
                    i = teclado.nextInt();
                    teclado.nextLine();
                    alterarFuncionario(i);
                    break;
                case 5:
                    System.out.println("5 - Exibir funcionário");
                    System.out.println();
                    System.out.println("Digite o índice para exibir as informações do funcionário ");
                    i = teclado.nextInt();
                    teclado.nextLine();
                    exibirFuncionario(i);
                    break;
                case 6:
                    System.out.println("6 - Exibir todos os funcionários");
                    System.out.println();
                    exibirFuncionarios();
                    break;
                case 7:
                    System.out.println("7 - Sair");
                    break;
                default:
                    System.out.println("Opção inválida! Digite um dos números da lista.");
                    break;
            }
        }
        while (opcao != 7);

    }

}