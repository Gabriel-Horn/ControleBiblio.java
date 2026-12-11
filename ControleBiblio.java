import java.util.Scanner;

import model.Aluno;
import model.Livro;
import model.Emprestimo;

public class ControleBiblio {
    public static void main(String args[]) {

        Scanner scanner = new Scanner(System.in);

        String nome = "";
        String turma = "";
        String numero = "";
        String matricula = "";
       

        Aluno aluno = new Aluno(nome, turma, numero, matricula);

        int opcao = 0;
    
        while (opcao != 6) {
            // Limpa a tela e posiciona o cursor no topo antes de mostrar o menu
            System.out.print("\033[H\033[2J");
            System.out.flush();
            System.out.println("=== MENU ===");
            System.out.println("1 - Cadastre-se");
            System.out.println("2 - Emprestrar livro");

            opcao = scanner.nextInt();
        
            scanner.nextLine(); // Limpa o ENTER do teclado

            switch (opcao) {
                case 1:
                    System.out.println("Qual seu nome?");
                    nome = scanner.nextLine();

        
                    System.out.println("Qual sua turma?");
                    turma = scanner.nextLine();

        
                    System.out.println("Qual seu numero?");
                    numero = scanner.nextLine();

        
                    System.out.println("Qual sua matricula?");
                    matricula = scanner.nextLine();

                    System.out.println("nome: " + aluno.getNome());
                    System.out.println("turma: " + aluno.getTurma());
                    System.out.println("numero: " + aluno.getNumero());
                    System.out.println("matricula: " + aluno.getMatricula());

                break;

            }

         }

        

    }
}
