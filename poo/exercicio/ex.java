package exercicio;

import java.util.Locale;
import java.util.Scanner;
import exercicio.Conta;

public class ex {
    public static Conta criarConta(Scanner sc){

        int number;
        String name;
        char hasInitialDeposit;
        double initialDeposit;
        Conta userConta;

        System.out.print("Enter account number: ");
        number = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter account holder: ");
        name = sc.nextLine();
        System.out.print("Is there na initial deposit (y/n)? ");
        hasInitialDeposit = sc.nextLine().toLowerCase().charAt(0);

        
        if(hasInitialDeposit == 'y'){
            System.out.print("Enter initial deposit value: ");
            initialDeposit = sc.nextDouble();
            userConta = new Conta(
                number,
                name,
                initialDeposit
            );
        }else{
            userConta = new Conta(
                number,
                name
            );
        }

        return userConta;

    }
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double  deposit , withdraw;
        Conta userConta = criarConta(sc);

        System.out.println("Account data :");
        System.out.println(userConta);
        
        System.out.print("Enter a deposit value: ");
        deposit = sc.nextDouble();
        userConta.deposito(deposit);
        System.out.println(userConta);
        
        System.out.print("Enter a withdraw value: ");
        withdraw = sc.nextDouble();
        userConta.saque(withdraw);
        System.out.println(userConta);

    }
}