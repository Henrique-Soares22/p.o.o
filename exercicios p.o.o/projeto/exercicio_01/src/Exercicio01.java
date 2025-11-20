import java.io.IOException;
import java.io.PrintWriter; 
import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite o número para a tabuada: ");
            int num = scanner.nextInt();

            
            String nomeArquivo = "tabuada_" + num + ".txt";

            
            try (PrintWriter gravarArq = new PrintWriter(nomeArquivo)) {
                
                System.out.println("Escrevendo no arquivo " + nomeArquivo + "...");
                
                
                for (int i = 1; i <= 10; i++) {
                    
                    gravarArq.println(num + " x " + i + " = " + (num * i));
                }
                
                System.out.println("✅ Concluído! A tabuada foi salva com sucesso.");
            }

        } catch (IOException e) {
            System.out.println("❌ Erro ao criar o arquivo: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}