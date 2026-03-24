package src.problema3;

import java.util.Scanner;
import java.util.Locale;
import entities.problema3.Product;

public class loja {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Product data:");
        System.out.print("Name: ");
        String productName = sc.nextLine();
        System.out.print("Price: ");
        double productPrice = sc.nextDouble();
        System.out.print("Quantity: ");
        int productQuantity = sc.nextInt();

        Product product = new Product(
            productName , 
            productPrice , 
            productQuantity
        );
        
        
        showProductData("Product data" , product);
        
        System.out.print("Enter the number of products to be added in stock: ");
        productQuantity = sc.nextInt();
        product.addProduct(productQuantity);
        showProductData("Updated data" , product);
        
        System.out.print("Enter the number of products to be removed from stock: ");
        productQuantity = sc.nextInt();
        product.removeProduct(productQuantity);
        showProductData("Updated data" , product);
    }

    public static void showProductData(String message,Product product){
        System.out.printf("%s : %s , $ %.2f , %d units Total : $ %.2f%n",message , product.getName() , product.getPrice() , product.getQuantity() , product.calculateTotal());
    }
}
