public class Aluno {

    String nome;
    double nota;

    public void exibirDados()
    {
        System.out.println(nome + " - " + nota);
    }

    public void verificarSituacao()
    {
        if (nota < 5)
        {
            System.out.println("Reprovado");
        } else if (nota < 7) {
            System.out.println("Recuperação");
        }
        else
        {
            System.out.println("Aprovado");
           }
    }
}


