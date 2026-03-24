import java.util.Scanner;
import java.util.Locale;


public class ex4 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int number;

        
        while(true){
            System.out.print("Digite um numero (maior que 1 e menor que 1000) ");
            number = sc.nextInt();
            if(1 <= number && number <= 1000) break;
        };

        for(int i = 1 ; i <= number ; i++){
            if(i % 2 == 0) System.out.println(i);
        };

    }
}