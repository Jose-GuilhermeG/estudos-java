package entities.problema3;

public class Product {
    String Name;
    private double Price;
    private int Quantity;

    public Product(String Name , double Price , int Quantity){
        this.Name = Name;
        this.Price = Price;
        this.Quantity = Quantity;
    }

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

    public String getName() {
        return Name;
    }

    public void setName(String Name){
        this.Name = Name;
    }

    public double getPrice(){
        return Price;
    }

    public void setPrice(double Price){
        this.Price = Price;
    }

    public int getQuantity(){
        return Quantity;
    }

}