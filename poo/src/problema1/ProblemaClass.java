package src;

import java.util.Locale;
import java.util.Scanner;

import entryti.Triangulo;

public class ProblemaClass{
    public static double calcularAreaTriangulo( Triangulo triangulo){
        double p , formula;
        p = (triangulo.a + triangulo.b + triangulo.c) / 2;
        formula = p * (p - triangulo.a) * (p - triangulo.b) * (p - triangulo.c);
        return (float) Math.sqrt(formula);
    }
    public static double calcularTriangulo(String nomeTriangulo , Scanner sc){
        System.out.println("Escreva as medidas do triangulo " + nomeTriangulo);
        Triangulo triangulo = new Triangulo();
        triangulo.a = sc.nextFloat();
        triangulo.b = sc.nextFloat();
        triangulo.c = sc.nextFloat();
        return calcularAreaTriangulo(triangulo);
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