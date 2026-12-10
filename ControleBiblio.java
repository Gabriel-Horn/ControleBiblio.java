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

        System.out.println("nome" + Aluno.getNome());
        System.out.println("turma" + Aluno.getTurma());
        System.out.println("numero" + Aluno.getNumero());
        System.out.println("matricula" + Aluno.getMatricula());

        scanner.close();

    }
}
