package exercicios.entities.models;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

public class Installment {
    private LocalDate dueDate;
    private Double amount;
    private final SimpleDateFormat sdf = new SimpleDateFormat("DD/MM/yyyy");

    public Installment(LocalDate dueDate, Double amount) {
        this.dueDate = dueDate;
        this.amount = amount;
    }

    public LocalDate getDueDate(){
        return dueDate;
    }

    public Double getAmount(){
        return amount;
    }

    @Override
    public String toString(){
        return sdf.format(dueDate) + " - " + amount;
    }
    
}