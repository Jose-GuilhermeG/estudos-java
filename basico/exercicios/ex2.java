import java.util.Scanner;

public class ex2{

    public static int plus(int numberOne , int numberTwo){
        return numberOne + numberTwo;
    };

    public static void main(String[] args){
        int result , numberOne , numberTwo ;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o primeiro numero");
        numberOne = sc.nextInt();
        System.out.println("Digite o Segundo numero");
        numberTwo = sc.nextInt();
        result = plus(numberOne , numberTwo);
        System.out.printf("Soma = %d" , result);
        sc.close();
    };
}