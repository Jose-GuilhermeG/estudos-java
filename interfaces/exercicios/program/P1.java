package exercicios.program;

import exercicios.entities.models.Contract;
import exercicios.entities.services.ContractService;
import exercicios.entities.services.PaypalService;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class P1 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-DD");

        Contract currentContract;
        ContractService service = new ContractService(new PaypalService());
        double totalValue;
        LocalDate date;
        Integer contractNumber , installmentsNumber;

        System.err.println("Entre os dados do contrato: ");
        System.out.print("Numero :");
        contractNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Data (dd/MM/yyyy) :");
        date = LocalDate.parse(sdf.format(sc.nextLine()));
        System.out.println("Valor do contrato");
        totalValue = sc.nextDouble();
        sc.nextLine();
        System.out.println("Numero de parcelas");
        installmentsNumber =sc.nextInt();

        currentContract = new Contract(
            contractNumber , date , totalValue
        );

        service.processContract(currentContract, installmentsNumber);


        sc.close();
    }
}