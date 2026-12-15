import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("");
        // LocalTime apertura = LocalTime.of(8, 0);
        // LocalTime.parse(texto)
        // DateTimeParseException
        Random rand = new Random();
        Parking parking = new Parking();
        parking.inicializar(rand.nextInt(123457));
        System.out.println(parking.toString());

    }
}
