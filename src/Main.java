import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Cliente> clientes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 0 -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("\n============================");
        System.out.println("   MENU DE SERVIÇOS");
        System.out.println("============================");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Listar Clientes");
        System.out.println("0 - Sair");
        System.out.println("============================");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void cadastrarCliente() {
        System.out.println("\n--- CADASTRO DE CLIENTE ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        System.out.print("CPF (apenas números): ");
        String cpf = scanner.nextLine().trim();

        System.out.print("Data de Nascimento (DD/MM/AAAA): ");
        String dataNascimento = scanner.nextLine().trim();

        if (nome.isEmpty() || cpf.isEmpty() || dataNascimento.isEmpty()) {
            System.out.println("Nome, CPF e data de nascimento são obrigatórios. Cadastro cancelado.");
            return;
        }

        Cliente cliente = new Cliente(nome, cpf, dataNascimento);

        cadastrarEnderecos(cliente);

        clientes.add(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private static void cadastrarEnderecos(Cliente cliente) {
        System.out.println("\n--- ENDEREÇOS DO CLIENTE ---");

        String continuar = "s";
        while (continuar.equalsIgnoreCase("s")) {
            System.out.println("\nNovo Endereço:");

            System.out.print("Logradouro (rua/av): ");
            String logradouro = scanner.nextLine().trim();

            System.out.print("Bairro: ");
            String bairro = scanner.nextLine().trim();

            System.out.print("Cidade: ");
            String cidade = scanner.nextLine().trim();

            System.out.print("CEP (apenas números): ");
            String cep = scanner.nextLine().trim();

            System.out.print("Descrição (ex: casa, trabalho): ");
            String descricao = scanner.nextLine().trim();

            if (logradouro.isEmpty() || bairro.isEmpty() || cidade.isEmpty() || cep.isEmpty()) {
                System.out.println("Logradouro, bairro, cidade e CEP são obrigatórios. Endereço não adicionado.");
            } else {
                cliente.adicionarEndereco(new Endereco(logradouro, bairro, cidade, cep, descricao));
                System.out.println("Endereço adicionado.");
            }

            System.out.print("Deseja adicionar outro endereço? (s/n): ");
            continuar = scanner.nextLine().trim();
        }
    }

    private static void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.println("Total: " + clientes.size() + " cliente(s)\n");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i));
            System.out.println();
        }
    }
}
