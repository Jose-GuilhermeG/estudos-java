
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Ex4 {
    public static void main(String[] args) {
        String filePath = "./teste.txt";
        String[] fileContent = new String[] {
            "Bom dia grupo",
            "como estao",
            "a familia esta bem",
        };
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))){
            for (String text : fileContent) {
                bw.write(text);
                bw.newLine();
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}