import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

public class java95 {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2023, 10, 5);
        System.out.println(date);
        LocalTime time = LocalTime.of(10, 30, 45);
        System.out.println(time);
        LocalTime time1 = LocalTime.now(ZoneId.of("GMT"));
        System.out.println(time1);
        for (String s : ZoneId.getAvailableZoneIds()) {
            System.out.println(s);
        }

    }
}
