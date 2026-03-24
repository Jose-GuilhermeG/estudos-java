package entities.problema2;


public class Product {
    public String Name;
    public double Price;
    public int Quantity;

    public double calculateTotal(){
        return Price * Quantity;
    }

    public void addProduct(int quantity){
        this.Quantity += quantity;
    }

    public void removeProduct(int quantity){
        this.Quantity -= quantity;
    }

    public String toSting(){
        return Name;
    }
}