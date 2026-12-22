import java.time.LocalDate;

public class D3Q3 {
    public static void main(String[] args) {

        LocalDate currentDate =
                LocalDate.of(2026, 12, 21);

        LocalDate nextDate =
                currentDate.plusDays(1);

        System.out.println("Next Date: " + nextDate.format(
                java.time.format.DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy")));
    }
}

