package Program;

import java.util.Scanner;

public  class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] vetor = sc.nextLine().split(" ");

        try{
            int position = sc.nextInt();
            System.out.print(vetor[position]);
        }catch(ArrayIndexOutOfBoundsException e){
            e.printStackTrace();
        }finally{
            System.out.println("Final do programa");
        }

        sc.close();
    }
}