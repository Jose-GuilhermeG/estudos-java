import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import aulas.services.CalculaService;
import aulas.entities.Product;

public class GenericsDelimitados {
    public static void main(String[] args) {

        ArrayList<Product> listNumbers = new ArrayList<>();

        String filePath = "./values.txt";

        try(BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line = br.readLine();
            
            while(line != null){
                String[] fields = line.split(",");
                Product product = new Product(fields[0] , Double.parseDouble(fields[1]));
                listNumbers.add(product);
                line = br.readLine();
            }

            Product maxItemList = CalculaService.max(listNumbers);
            System.err.printf("max : %s" , maxItemList);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}