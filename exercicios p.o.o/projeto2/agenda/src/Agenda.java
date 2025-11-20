import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Agenda {
    private List<Contatinho> listaContatinhos;
    private final String NOME_ARQUIVO = "agenda_contatinhos.txt";

    public Agenda() {
        this.listaContatinhos = new ArrayList<>();
    }

    // Adicionar na lista
    public void addContatinho(Contatinho c) {
        this.listaContatinhos.add(c);
    }

    // Ordenar e Salvar (Exercício 03)
    public void salvarAgenda() {
        if (listaContatinhos.isEmpty()) {
            System.out.println("⚠️ A lista está vazia. Adicione contatos antes de salvar.");
            return;
        }

        // 1. Ordena
        Collections.sort(listaContatinhos, new Comparator<Contatinho>() {
            @Override
            public int compare(Contatinho c1, Contatinho c2) {
                return c1.getNome().compareToIgnoreCase(c2.getNome());
            }
        });

        // 2. Salva
        try (PrintWriter escritor = new PrintWriter(new FileWriter(NOME_ARQUIVO))) {
            for (Contatinho c : listaContatinhos) {
                String linha = c.getNome() + "#" + c.getEmail() + "#" + c.getTelefone() + "#" + c.getCategoria();
                escritor.println(linha);
            }
            System.out.println("💾 Agenda ordenada e salva com sucesso em '" + NOME_ARQUIVO + "'!");
        } catch (IOException e) {
            System.out.println("❌ Erro ao salvar: " + e.getMessage());
        }
    }

    // Buscar no Arquivo (Exercício 04)
    public Contatinho buscarNoArquivo(String nomeBusca) {
        File arquivo = new File(NOME_ARQUIVO);

        if (!arquivo.exists()) {
            System.out.println("⚠️ Arquivo não encontrado. Salve a agenda primeiro.");
            return null;
        }

        try (Scanner leitor = new Scanner(arquivo)) {
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] dados = linha.split("#");

                if (dados.length >= 4) {
                    if (dados[0].equalsIgnoreCase(nomeBusca)) {
                        return new Contatinho(dados[0], dados[1], dados[2], dados[3]);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Erro na leitura: " + e.getMessage());
        }
        return null;
    }
}