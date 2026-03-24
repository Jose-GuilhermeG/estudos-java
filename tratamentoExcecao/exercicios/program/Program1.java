package exercicios.program;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Scanner;
import exercicios.models.entities.Reservation;
import java.text.ParseException;
import java.util.Date;
import exercicios.models.exceptions.DataException;


class Program1 {

    public static Reservation reservationFactory(Integer roomNumber , Date checkin , Date chekout) throws DataException {
        return new Reservation(
            roomNumber , checkin , chekout
        );
    }

    public static Reservation createReservation(Scanner sc  , SimpleDateFormat sdf){
        Date checkin , checkout;
        Integer roomnNmber;
        while (true){
            try{
                System.out.println("Room number: ");
                roomnNmber = sc.nextInt();
                sc.nextLine();
                System.out.println("Check-in date (dd/MM/yyyy): ");
                checkin = sdf.parse(sc.nextLine());
                System.out.println("Check-out date (dd/MM/yyyy): ");
                checkout = sdf.parse(sc.nextLine());
                return reservationFactory(roomnNmber,checkin,checkout);
            }catch ( ParseException e )  {
                System.err.println("Digite uma data valida");
            }catch (DataException e){
                System.out.println(e);
            }
        }
    }
    
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Reservation reservation = createReservation(sc, sdf);
        System.out.println(reservation);
        sc.close();
    }

}