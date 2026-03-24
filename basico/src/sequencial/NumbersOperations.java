import java.util.Scanner ;
import java.util.Locale;

public class NumbersOperations{

    public static float numberOne;
    public static float numberTwo;

    public static float add(float number1 , float number2){
        return number1 + number2;
    };

    public static float sub(float number1 , float number2){
        return number1 - number2;
    };

    public static float divideOperation(float number1 , float number2){
        return number1 / number2;
    };

    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        while(true){
            Scanner scan = new Scanner(System.in);
            System.out.println("Digite o primeiro numero: ");
            numberOne = scan.nextFloat();
            System.out.println("Digite o Segundo numero: ");
            numberTwo = scan.nextFloat();
    
            float addResult = add(numberOne , numberTwo);
            float subResult = sub(numberOne , numberTwo);
            float divideResult = divideOperation(numberOne ,numberTwo);
            System.out.printf("Result add : %.2f%n Result sub :  %.2f%n Result divide : %.2f%n",addResult , subResult , divideResult);

            System.out.print("Sair ?");
            boolean exit = scan.nextBoolean();
            if(exit) break;
        };
    };

}