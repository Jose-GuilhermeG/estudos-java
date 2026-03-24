package entities.problema3;

import java.util.Date;

public class Order {
    private Date date;
    private Product product;

    public Order(Date date , Product product){
        this.date = date;
        this.product = product;
        this.product.Name = "TV";
    }


}