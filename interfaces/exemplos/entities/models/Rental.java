package exemplos.entities.models;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Rental{
    private String carModel;
    private Date pickup;
    private Date returnDate;
    private Double priceHour;
    private Double priceDay;

    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    public Rental(String carModel, Date pickup, Date returnDate, Double priceHour, Double priceDay) {
        this.carModel = carModel;
        this.pickup = pickup;
        this.returnDate = returnDate;
        this.priceHour = priceHour;
        this.priceDay = priceDay;
    }

    public double getDuration(){
        long duration = returnDate.getTime() - pickup.getTime();
        return (double) duration / TimeUnit.HOURS.toMillis(1);
    }

    public static double applyTax(double value){
        double tax;
        if(value <= 100){
            tax = 0.20;
        }else{
            tax = 0.15;
        }

        double valuWithTax = value + (value * tax);

        return valuWithTax;
    }

    public double getPaymant(){
        double timeToDays ,time = getDuration();
        double value,totalValue;
        if (time < 24) {
            value = priceHour * Math.ceil(time);
        }else{
            timeToDays = time / 24;
            value = priceDay * Math.ceil(time);
        }
        totalValue = Rental.applyTax(value);
        return totalValue;
    }
}