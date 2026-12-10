package model;

public class Livro {

     //Atributos
    private String titulo;
    private String editora;
    private String autor;
    private String id;

    //Contrutor com parametros
        
    public Livro(String titulo, String editora, String autor, String id) {
            
        this.titulo = titulo;
        this.editora = editora;
        this.autor = autor;
        this.id = id;

    }

    //Contrutor sem parametros
    public Livro() {

    }


};
