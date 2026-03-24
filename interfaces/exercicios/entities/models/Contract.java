package exercicios.entities.models;

import java.time.LocalDate;

public class Contract {
    private Integer number;
    private LocalDate date;
    private Double totalValue;

    public Contract(Integer number, LocalDate date, Double totalValue) {
        this.number = number;
        this.date = date;
        this.totalValue = totalValue;
    }

    public Double getTotalValue(){
        return totalValue;
    }

    public Integer getNumber(){
        return number;
    }

    public LocalDate getDate(){
        return date;
    }

}