
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Ex2 {
    public static void main(String[] args) {
        String filePath = "./teste.txt";
        FileReader fr = null;
        BufferedReader br = null;

        try {
            fr = new FileReader(filePath);
            br = new BufferedReader(fr);

            String line = br.readLine();

            while(line != null){
                System.out.println(line);
                line = br.readLine();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }   
    }
}