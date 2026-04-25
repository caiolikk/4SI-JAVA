import java.time.LocalDate;
import java.time.Period;

public class Pessoa {

    private String nome;
    private LocalDate dataNascimento;
    private int idade;

    public Pessoa(String nome)
    {
        this.nome = nome;
    }

    public void setNome(String nome)
    {
        this.nome = nome;
    }

    public String getNome()
    {
        return this.nome;
    }

    public void setDataNascimento(LocalDate dataNascimento)
    {
        this.dataNascimento = dataNascimento;
    }

    public LocalDate getDataNascimento()
    {
        return this.dataNascimento;
    }

    public int getIdade()
    {
        return this.idade;
    }

    public void calcularIdade()
    {
        LocalDate hoje = LocalDate.now();

        Period periodo = Period.between(this.dataNascimento, hoje);

        this.idade = periodo.getYears();
    }


    public void exibirDados()
    {
        System.out.println("Nome: " + this.nome);
        System.out.println("Data de nascimento: " + this.dataNascimento);
        System.out.println("Idade: " + this.idade);
    }

}
