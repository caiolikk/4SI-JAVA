import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int qtdAlunosTurma;
        double[] notas;
        double somaNotas, mediaTurma, maiorNota, menorNota;
        int qtdAlunosAprovados, qtdAlunosReprovados, qtdAlunosRecuperacao;

        do {
            System.out.println("Digite a quantidade de alunos da turma: ");
            qtdAlunosTurma = teclado.nextInt();
        }
        while (qtdAlunosTurma <= 0);

        notas = new double[qtdAlunosTurma];

        for (int i = 0; i < qtdAlunosTurma; i++) //i = i + 1
        {
            do {
                System.out.println("Digite a nota do aluno " + (i + 1));
                notas[i] = teclado.nextDouble();
            }
            while (notas[i] < 0 || notas[i] > 10);

        }

        somaNotas = notas[0];
        maiorNota = notas[0];
        menorNota = notas[0];

        for (int i = 1; i < qtdAlunosTurma; i++)
        {
            somaNotas += notas[i]; //somaNotas = somaNotas + notas[i];

            if(notas[i] > maiorNota)
            {
                maiorNota = notas[i];
            }

            if(notas[i] < menorNota)
            {
                menorNota = notas[i];
            }

        }

        mediaTurma = somaNotas/qtdAlunosTurma;

        System.out.println("Média da turma: " + mediaTurma);
        System.out.println("Maior nota: " + maiorNota);
        System.out.println("Menor nota: " + menorNota);

        qtdAlunosAprovados = 0;
        qtdAlunosRecuperacao = 0;
        qtdAlunosReprovados = 0;

        for(int i = 0; i < qtdAlunosTurma; i++)
        {
            if (notas[i] >= 6)
            {
                qtdAlunosAprovados++;
            }
            else
            {
                if(notas[i] >= 4)
                {
                    qtdAlunosRecuperacao++;
                }
                else
                {
                    qtdAlunosReprovados++;
                }
            }
        }

        System.out.println("Quantidade de alunos aprovados " + qtdAlunosAprovados);
        System.out.println("Quantidade de alunos de recuperação " + qtdAlunosRecuperacao);
        System.out.println("Quantidade de alunos reprovados " + qtdAlunosReprovados);

    }
}