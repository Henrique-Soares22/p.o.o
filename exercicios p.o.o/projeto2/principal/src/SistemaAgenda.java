import java.util.Scanner;

public class SistemaAgenda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcao = 0;

        System.out.println("bem-vindo ao Sistema de Agenda!");

        // Loop infinito até o usuário escolher Sair
        while (opcao != 4) {
            System.out.println("\n---------------- MENU ----------------");
            System.out.println("1 - Adicionar Contatinho");
            System.out.println("2 - Salvar Agenda (Ordena e cria Arquivo)");
            System.out.println("3 - Buscar Contatinho no Arquivo");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            // Lê a opção e limpa o buffer do teclado
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir o \n que sobra
            } else {
                scanner.nextLine(); // Limpa entrada inválida
                opcao = 0;
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n--- Novo Cadastro ---");
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    
                    System.out.print("Telefone: ");
                    String tel = scanner.nextLine();
                    
                    System.out.print("Categoria (Ex: Amigo, Trabalho): ");
                    String cat = scanner.nextLine();

                    Contatinho novo = new Contatinho(nome, email, tel, cat);
                    agenda.addContatinho(novo);
                    System.out.println("✅ Contato adicionado na memória temporária.");
                    break;

                case 2:
                    System.out.println("\n--- Salvando ---");
                    // Isso executa o Exercício 03 (Ordenar e Salvar)
                    agenda.salvarAgenda();
                    break;

                case 3:
                    System.out.println("\n--- Busca no Arquivo ---");
                    System.out.print("Digite o nome exato para buscar: ");
                    String busca = scanner.nextLine();

                    // Isso executa o Exercício 04 (Ler do txt e retornar objeto)
                    Contatinho resultado = agenda.buscarNoArquivo(busca);

                    if (resultado != null) {
                        System.out.println("🔎 ENCONTRADO: " + resultado.toString());
                    } else {
                        System.out.println("❌ Contato não encontrado no arquivo.");
                    }
                    break;

                case 4:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }
}