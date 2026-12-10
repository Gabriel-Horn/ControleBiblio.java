package model;

public class Emprestimo {

    //Atributos
        
    private String nomeal;
    private String nomeli;
    private String data;


    //Contrutor com parametros
        
   public Emprestimo(String nomeal, String nomeli, String data) {
            
        this.nomeal = nomeal;
        this.nomeli = nomeli;
        this.data = data;
    }

    //Contrutor sem parametros
     public Emprestimo() {

    }
    
    //getters e setters
        
    public String getNomeal() {
        return this.nomeal;
    }
        
    public void setNomeal(String nomeal) {
        this.nomeal = nomeal;
    }

    public String getNomeli() {
        return this.nomeli;
    }
        
    public void setNomeli(String nomeli) {
        this.nomeal = nomeli;
    }
       
    public String getData() {
        return this.data;
    }
        
    public void setData(String data) {
        this.data = data;
    }
       
};
