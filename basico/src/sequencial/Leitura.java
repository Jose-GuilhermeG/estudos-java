import java.util.Scanner;
import java.util.Locale;

public class Leitura {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int mynumber = sc.nextInt();
        sc.nextLine();
        String myText = sc.nextLine();
        System.out.println("Voce digitou : " + myText);
        System.out.println(mynumber);
        String setenceOne , setenceTwo, setenceThree;

        setenceOne = sc.nextLine();
        setenceTwo = sc.nextLine();
        setenceThree = sc.nextLine();

        System.out.println("Voce escreveu : " + setenceOne);
        System.out.println("Voce escreveu : " + setenceTwo);
        System.out.println("Voce escreveu : " + setenceThree);

        sc.close();
    };  
}