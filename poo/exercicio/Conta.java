package exercicio;

public class Conta {
    private int numeroConta;
    private String nomeTitular;
    private double valorInical;
    private double saldo;
    private final float taxaBanco = 5;

    public Conta(int numeroConta , String nomeTitular , double valorInical){
        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
        this.valorInical = valorInical;
        this.saldo += valorInical;
    }

    public Conta(int numeroConta , String nomeTitular){
        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
    }

    public int getNumeroConta(){
        return numeroConta;
    }

    public String getNomeTitular(){
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular){
        this.nomeTitular = nomeTitular;
    }

    public double getValorInicial(){
        return valorInical;
    }

    public double getSaldo(){
        return saldo;
    }

    public void saque(double quantia){
        this.saldo -= quantia + taxaBanco;
    }

    public void deposito(double quantia){
        this.saldo += quantia;
    }

    public String toString(){
        return "Account " + numeroConta + ", holder: " + nomeTitular + ", balance: " + String.format("%.2f",saldo);
    }
    
}