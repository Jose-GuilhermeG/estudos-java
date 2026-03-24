package exercicios.models.entities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import exercicios.models.exceptions.DataException;

public class Reservation {
    private Integer roomNumber;
    private Date checkin;
    private Date checkout;

    private final static SimpleDateFormat dateStringFormat = new  SimpleDateFormat("dd/MM/yyyy"); 

    public Reservation(Integer roomNumber, Date checkin, Date checkout) throws DataException {
        this.roomNumber = roomNumber;
        if(checkout.before(checkin)){
            throw new DataException("Error in reservation: Check-out date must be after check-in date");
        }
        this.checkin = checkin;
        this.checkout = checkout;   
    }

    public Integer getRoomNumber(){
        return roomNumber;
    }

    public void setRoomNumber(Integer newRoomNumber){
        this.roomNumber = newRoomNumber;
    }

    public Date getCheckIn(){
        return checkin;
    }
    
    public Date getCheckOut(){
        return checkout;
    }

    public long duration(){
        long diff = checkout.getTime() - checkin.getTime();
        return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS); 
    }

    public void updateDates(Date checkin , Date checkout) throws DataException{
        if(checkout.before(checkin)){
            throw new DataException("Error in reservation: Check-out date must be after check-in date");
        }
        this.checkin = checkin;
        this.checkout = checkout;
    } 

    @Override
    public String toString(){
        return "Room " + roomNumber + ", check-in : " + dateStringFormat.format(checkin) + ", check-out: " + dateStringFormat.format(checkout) + ", " + duration();
    }
}