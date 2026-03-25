package aulas;

import java.util.Scanner;
import aulas.services.PrintService;

public class Ex1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        PrintService<Integer> service = new PrintService<>();
        int numbersQuantity ;

        System.out.print("How Many values? ");
        numbersQuantity = sc.nextInt();

        for(int i = 0 ; i < numbersQuantity ; i++){
            int number = sc.nextInt();
            service.addValue(number);
        }

        service.print();
        System.out.printf("First: %d" , service.first());

    }
}