import java.util.Scanner;

import model.Aluno;
import model.Livro;
import model.Emprestimo;

public class ControleBiblio {
    public static void main(String args[]) {

        Scanner scanner = new Scanner(System.in);

        //Aluno
        String nome = "";
        String turma = "";
        String numero = "";
        String matricula = "";

        Aluno aluno = new Aluno(nome, turma, numero, matricula);


        //Livros
        Livro livro_1 = new Livro("A pirâmide vermelha", "Intrínseca", "Rick Riordan", "1");

        Livro livro_2 = new Livro("O pequeno príncipe", "Agir", "Antoine de Saint-Exupéry", "2");

        Livro livro_3 = new Livro("A metamorfose", "Antofágica", "Franz Kafka", "3");

        Livro livro_4 = new Livro("O rei amarelo", "Darkside", "Robert William Chambers", "4");
      
        int opcao = 0;
    
        while (opcao != 6) {
            // Limpa a tela e posiciona o cursor no topo antes de mostrar o menu
            
            
            System.out.print("\033[H\033[2J");
            System.out.print("Entrou no while");            
            //System.out.flush();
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

                

            case 2:
                 System.out.println("=== LIVROS ===");
                 System.out.println(livro_1.getTitulo());
                 System.out.println(livro_1.getEditora());
                 System.out.println(livro_1.getAutor());
                 System.out.println(livro_1.getId());
                 System.out.println("Tecle Enter para voltar ao menu");
                 scanner.nextLine();


            break; 
            }

             
                

         }

        scanner.close();

    }
}
