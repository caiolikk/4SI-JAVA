import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Funcionario [] vetorFuncionario = new Funcionario[10];

        String nome;
        double salario;
        String cargo;

        for(int i = 0; i < 3; i++) {
            System.out.println("Digite o nome do funcionário: ");
            nome = teclado.nextLine();

            System.out.println("Digite o salário do funcionário: ");
            salario = teclado.nextDouble();

            teclado.nextLine();

            System.out.println("Digite o cargo do funcionário: ");
            cargo = teclado.nextLine();

            Funcionario funcionario = new Funcionario(nome, salario, cargo);

            vetorFuncionario[i] = funcionario;
        }

        System.out.println();
        System.out.println("Cargo - Nome - Salário");

        for(int i = 0; i < 3; i++)
        {
            System.out.print(vetorFuncionario[i].getCargo() + ": " + vetorFuncionario[i].getNome());
            System.out.printf(" R$ %.2f%n", vetorFuncionario[i].getSalario());
        }


    }
}