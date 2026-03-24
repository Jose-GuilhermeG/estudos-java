package exemplos.entities;

public class Produto{
    private String nome;
    private double preco;

    public Produto(String nome , double preco){
        this.nome = nome;
        this.preco = preco;
    }

    public void setnome(String nome){
        this.nome = nome;
    }
    public void setpreco(double preco){
        this.preco = preco;
    }
    public String getnome(){
        return nome;
    }
    public double getpreco(){
        return preco;
    }
}