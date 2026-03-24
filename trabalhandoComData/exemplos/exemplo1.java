package exemplos;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Instant;

public class exemplo1 {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        LocalDateTime nowWithTime = LocalDateTime.now();
        Instant nowGlobal = Instant.now();

        LocalDate parseLocalDate = LocalDate.parse("2025-01-12"); 

        System.out.println(now);
        System.out.println(nowWithTime);
        System.out.println(nowGlobal);
        System.out.println(parseLocalDate);

    }
}
