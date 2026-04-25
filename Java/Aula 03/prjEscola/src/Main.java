import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        Aluno novoAluno = new Aluno();

        System.out.println("Digite o nome do aluno:");
        novoAluno.nome = teclado.nextLine();

        System.out.println("Digite a nota do aluno:");
        novoAluno.nota = teclado.nextDouble();

        teclado.nextLine();

        novoAluno.exibirDados();
        novoAluno.verificarSituacao();

        Aluno outroAluno = new Aluno();

        System.out.println("Digite o nome do aluno:");
        outroAluno.nome = teclado.nextLine();

        System.out.println("Digite a nota do aluno:");
        outroAluno.nota = teclado.nextDouble();

        teclado.nextLine();

        outroAluno.exibirDados();
        outroAluno.verificarSituacao();

    }
}