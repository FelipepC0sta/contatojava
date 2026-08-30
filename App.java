import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Contato[] contatos = new Contato[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Contato " + (i + 1));
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine();
            contatos[i] = new Contato(nome, telefone);
        }

        System.out.println("\n Contatos cadastrados");
        for (int i = 0; i < 3; i++) {
            System.out.println("Contato " + (i + 1) + ": " + contatos[i]);
        }
        System.out.println("\n Modificar contatos");
        for (int i = 0; i < 3; i++) {
            System.out.println("Modificar Contato " + (i + 1));
            System.out.print("Novo nome: ");
            contatos[i].setNome(scanner.nextLine());
            System.out.print("Novo telefone: ");
            contatos[i].setTelefone(scanner.nextLine());
        }

        System.out.println("\n Contatos atualizados");
        for (int i = 0; i < 3; i++) {
            System.out.println("Contato " + (i + 1) + ": " + contatos[i]);
        }

        scanner.close();
    }
}
