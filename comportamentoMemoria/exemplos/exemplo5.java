package exemplos;

import java.util.Scanner;
import java.util.Locale;

public class exemplo5 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] list =  new int[n][n];

        for(int row = 0 ; row < list.length ; row++){
            System.out.println("Digite os numeros da linha");
            int[] currentRow = list[row];

            for(int coll = 0 ; coll < currentRow.length ; coll++){
                currentRow[coll] = sc.nextInt();
            };
        }

        System.out.println("Todos os numeros negativos:");
        
        for(int[] row : list){
            for(int coll : row){
                if(coll < 0) System.out.print(coll + " ");
            }
        }
        
        System.out.println("Todos os numeros na diaganal:");

        for(int contador = 0 ; contador < list.length ; contador++){
            int currentcoll ;
            currentcoll = list[contador][contador];
            System.out.print(currentcoll + " ");
            
        }

        sc.close();
    }
}