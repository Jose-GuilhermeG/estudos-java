package exemplos.programs;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import exemplos.entities.models.Rental;

public class P1 {

    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

        System.out.print("Modelo do carro: ");
        String carModel = sc.nextLine();

        System.out.print("Data/hora de retirada (dd/MM/yyyy HH:mm): ");
        Date pickup = sdf.parse(sc.nextLine());

        System.out.print("Data/hora de devolução (dd/MM/yyyy HH:mm): ");
        Date returnDate = sdf.parse(sc.nextLine());

        System.out.print("Preço por hora: ");
        double priceHour = sc.nextDouble();

        System.out.print("Preço por dia: ");
        double priceDay = sc.nextDouble();

        Rental rental = new Rental(carModel,pickup,returnDate,priceHour,priceDay);

        // saída
        System.out.println(rental);

        sc.close();
    }
}
