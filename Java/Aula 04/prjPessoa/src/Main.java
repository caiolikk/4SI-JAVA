import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nome;
        String dataNascimentoTexto;
        LocalDate dataNascimento;

        System.out.println("Digite o nome: ");
        nome = teclado.nextLine();

        Pessoa pessoa1 = new Pessoa(nome);

        System.out.println("Digite a data de nascimento (dd/mm/aaaa):");
        dataNascimentoTexto = teclado.nextLine();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        dataNascimento = LocalDate.parse(dataNascimentoTexto, formato);

        pessoa1.setDataNascimento(dataNascimento);

        pessoa1.calcularIdade();

        pessoa1.exibirDados();

    }
}