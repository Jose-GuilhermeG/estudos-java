package exemplos.entities;

public class Funcionario {
    private Integer id;
    private String nome;
    private Double salario;

    public Funcionario(Integer id , String nome , Double salario){
        this.id = id;
        this.nome = nome;
        this.salario = salario;
    }

    public Integer getId(){
        return id;
    }

    public void realizarAumento(float porcentagem){
        this.salario = salario * (porcentagem / 100);
    }
}