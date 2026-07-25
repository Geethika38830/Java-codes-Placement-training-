import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Prg12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter DOB (dd-MM-yyyy HH:mm): ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        LocalDateTime dob = LocalDateTime.parse(sc.nextLine(), formatter);
        LocalDateTime now = LocalDateTime.now();

        Duration duration = Duration.between(dob, now);

        long secondsLived = duration.getSeconds();
        long minutesLived = duration.toMinutes();
        long hoursLived = duration.toHours();
        long daysLived = duration.toDays();

        System.out.println("\nDate of Birth : " + dob);
        System.out.println("Current Date & Time : " + now);

        System.out.println("\nYou have lived:");
        System.out.println("Days    : " + daysLived);
        System.out.println("Hours   : " + hoursLived);
        System.out.println("Minutes : " + minutesLived);
        System.out.println("Seconds : " + secondsLived);

        sc.close();
    }
}