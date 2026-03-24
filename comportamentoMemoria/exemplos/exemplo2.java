package exemplos;

import java.util.Scanner;
import java.util.Locale;

import exemplos.entities.Produto;


public class exemplo2{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.print("Digite o numero de produtos: ");
        int numeroProdutos = sc.nextInt();
        sc.nextLine();
        double precoTotal = 0;
        
        Produto[] produtos = new Produto[numeroProdutos];
        
        for (int i = 0 ; i < numeroProdutos ; i++) {
            String nomeProduto = sc.nextLine();
            double precoProduto = sc.nextDouble();
            sc.nextLine();
            precoTotal += precoProduto;
            Produto produto = new Produto(nomeProduto , precoProduto);
            produtos[i] = produto;
        }

        double media = precoTotal / numeroProdutos;

        System.out.printf("avg : %.2f%n", media);

        sc.close();

    }
}