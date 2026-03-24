package src.problema1;

import java.util.Scanner;

import entities.TrianguloMethod;

public class ProblemaMethod{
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
        Scanner sc = new Scanner(System.in);
        TrianguloMethod trianguloX , trianguloY;
        double trianguloXArea , trianguloYArea;
        trianguloX = new TrianguloMethod();
        trianguloY = new TrianguloMethod();
        trianguloXArea = trianguloX.calcularTriangulo("x",sc);
        trianguloYArea = trianguloY.calcularTriangulo("y",sc);
        mostrarResultados("x" , trianguloXArea);
        mostrarResultados("y" , trianguloYArea);
        mostrarMaior(trianguloXArea,"x",trianguloYArea,"y");
        sc.close();
    }
}