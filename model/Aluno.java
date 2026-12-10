package model;

public class Aluno {
    //Atributos
    private String nome;
    private String turma;
    private String numero;
    private String matricula;

    //Contrutor com parametros
        
    public Aluno(String nome, String turma, String numero, String matricula) {
            
        this.nome = nome;
        this.turma = turma;
        this.numero = numero;
        this.matricula = matricula;

    }

    //Contrutor sem parametros
     public Aluno() {

    }

     //getters e setters
        
    public String getNome() {
        return this.nome;
    }
        
    public void setNome(String nome) {
        this.nome = nome;
    }
        
    public String getTurma() {
        return this.turma;
    }
        
    public void setTurma(String turma) {
        this.turma = turma;
    }
        
    public String getNumero() {
        return this.numero;
    }
        
    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getMatricula() {
        return this.matricula;
    }
        
    public void setMatricula(String Matricula) {
        this.matricula = matricula;
    }

         
         
}




