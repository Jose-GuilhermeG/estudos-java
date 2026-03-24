import java.util.Scanner;

public class func {
    public static int Greter(int a , int b, int c){
        if(b < a && c < a){
            return a;
        }else if(a < b && c <b){
            return b;
        }

        return c;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int result = Greter(a,b,c);
        System.out.print(result);
        sc.close();
    }
}
