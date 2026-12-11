import java.util.Scanner;

import model.Aluno;
import model.Livro;
import model.Emprestimo;

public class ControleBiblio {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Qual seu nome?");
        String nome = sc.nextLine();

        
        System.out.println("Qual sua turma?");
        String turma = sc.nextLine();

        
        System.out.println("Qual seu numero?");
        String numero = sc.nextLine();

        
        System.out.println("Qual sua matricula?");
        String matricula = sc.nextLine();
        
        Aluno aluno = new Aluno(nome, turma, numero, matricula);

        System.out.println("nome: " + aluno.getNome());
        System.out.println("turma: " + aluno.getTurma());
        System.out.println("numero: " + aluno.getNumero());
        System.out.println("matricula: " + aluno.getMatricula());

        

    }
}
