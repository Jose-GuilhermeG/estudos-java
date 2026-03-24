import java.util.Locale;
import java.util.Scanner;

public class Problema{
    public static double calcularAreaTriangulo(double ladoA , double ladoB , double ladoC){
        double p , formula;
        p = (ladoA + ladoB + ladoC) / 2;
        formula = p * (p - ladoA) * (p - ladoB) * (p - ladoC);
        return (float) Math.sqrt(formula);
    }
    public static double calcularTriangulo(String nomeTriangulo , Scanner sc){
        System.out.println("Escreva as medidas do triangulo " + nomeTriangulo);
        double ladoA , ladoB , ladoC;
        ladoA = sc.nextFloat();
        ladoB = sc.nextFloat();
        ladoC = sc.nextFloat();
        return calcularAreaTriangulo(ladoA,ladoB,ladoC);
    }
    public static void mostrarResultados(String nomeTriangulo , double resultado ){
        System.out.printf("Triangulo %s area : %.2f%n",nomeTriangulo,resultado);
    }
    public static void mostrarMaior(double areaPrimeiroTriangulo , String nomePrimeiroTriangulo , double areaSegundoTriangulo , String nomeSegundoTriangulo){
        String mensagem = "O maior triangulo e :";
        if(areaPrimeiroTriangulo > areaSegundoTriangulo){
            mensagem += " " + nomePrimeiroTriangulo;
        }else if(areaPrimeiroTriangulo < areaSegundoTriangulo){
            mensagem += " " + nomeSegundoTriangulo;
        }else{
            mensagem += "nenhum , ambos são iguais";
        }
        System.out.println(mensagem);
    }
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double trianguloX , trianguloY;
        trianguloX = calcularTriangulo("x",sc);
        trianguloY = calcularTriangulo("y",sc);
        mostrarResultados("x" , trianguloX);
        mostrarResultados("y" , trianguloY);
        mostrarMaior(trianguloX,"x",trianguloY,"y");
        sc.close();
    }
}