package exemplos.entities;

import exemplos.entities.OrderStatus;

import java.time.Instant;

public class Order {
    private Integer id;
    private Instant date;
    private OrderStatus status;

    public Order(Integer id , OrderStatus status){
        this.id = id;
        this.status = status;
        this.date = Instant.now();
    }
    
    public Order(Integer id){
        this.id = id;
        this.status = OrderStatus.PENDING_PAYMENT;
        this.date = Instant.now();
    }
    public Order(Integer id , OrderStatus status , Instant date){
        this.id = id;
        this.status = status;
        this.date = date;
    }


}