package exemplos;

import java.util.Scanner;
import java.util.Locale;

public class exemplo1 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o numero de pessoas: ");
        int numeroDePessoas = sc.nextInt();
        float mediaAltura , totalAltura = 0;
        float[] alturas = new float[numeroDePessoas];

        for (int i = 0 ; i < alturas.length ; i++) {
            System.out.print("Digite sua altura: ");
            alturas[i] = sc.nextFloat();
        }

        for (float altura : alturas) {
            totalAltura += altura;
        }

        mediaAltura = totalAltura / alturas.length;

        System.out.printf("Media das alturas : %.2f%n",mediaAltura);

        sc.close();

    }
}