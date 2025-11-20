import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número da tabuada que deseja abrir: ");
        int num = scanner.nextInt();

        
        String nomeArquivo = "tabuada_" + num + ".txt";
        
        
        File arquivo = new File(nomeArquivo);

        
        if (arquivo.exists()) {
            
            
            try (Scanner leitorArquivo = new Scanner(arquivo)) {
                
                System.out.println("\n--- Conteúdo de " + nomeArquivo + " ---");
                
                
                while (leitorArquivo.hasNextLine()) {
                    String linha = leitorArquivo.nextLine();
                    System.out.println(linha);
                }
                
            } catch (FileNotFoundException e) {
                System.out.println("Erro ao carregar o arquivo.");
            }
            
        } else {
            
            System.out.println("\n⚠️ ERRO: O arquivo " + nomeArquivo + " não existe!");
            System.out.println("Dica: Execute o Exercício 01 primeiro para criar este arquivo.");
        }

        scanner.close();
    }
}