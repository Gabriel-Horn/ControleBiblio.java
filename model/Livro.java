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

    //getters e setters
        
    public String getTitulo() {
        return this.titulo;
    }
        
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
        
    public String getEditora() {
        return this.editora;
    }
        
    public void setEditora(String editora) {
        this.editora = editora;
    }
        
    public String getAutor() {
        return this.autor;
    }
        
    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getId() {
        return this.id;
    }
        
    public void setId(String id) {
        this.id = id;
    }


};
