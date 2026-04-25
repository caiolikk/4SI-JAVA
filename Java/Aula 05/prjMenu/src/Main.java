import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("Digite uma opção entre 1 e 3: ");
            opcao = teclado.nextInt();

            switch (opcao)
            {
                case 1:
                    System.out.println("Opção 1 selecionada! ");
                    break;
                case 2:
                    System.out.println("Opção 2 selecionada! ");
                    break;
                case 3:
                    System.out.println("Terminar a execução!");
                    break;

                default:
                    System.out.println("Digite uma opção válida!");
                    break;
            }
        } while (opcao != 3);
    }
}