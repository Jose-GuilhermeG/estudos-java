
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ex1{
    public static void main(String[] args) {
        Scanner fileSc ,sc = null;
        fileSc = new Scanner(System.in);
        try {
            String filePath = fileSc.nextLine();
            File file = new File(filePath);
            sc = new Scanner(file);
            while(sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }finally{
            if(sc != null){
                sc.close();
            }
            fileSc.close();
        }
    }
}