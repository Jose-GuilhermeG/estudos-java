package entities;

import java.util.Scanner;

public class TrianguloMethod{

    public double a;
    public double b;
    public double c;

    private double calcularAreaTriangulo(){
        double p , formula;
        p = (a + b + c) / 2;
        formula = p * (p - a) * (p - b) * (p - c);
        return Math.sqrt(formula);
    }

    public double calcularTriangulo(String nomeTriangulo , Scanner sc){
        System.out.println("Escreva as medidas do triangulo " + nomeTriangulo);
        a = sc.nextFloat();
        b = sc.nextFloat();
        c = sc.nextFloat();
        return calcularAreaTriangulo();
    }
}