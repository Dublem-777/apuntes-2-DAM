import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class Main {

    private static final int SPOTS = 5;
    private static final int VEHICLES = 30;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        Parking parking = new Parking(SPOTS, clock);

        for (int i = 1; i <= VEHICLES; i++) {
            new Thread(new Vehicle(parking, clock), String.format("Vehículo %02d", i)).start();
            // No llegan todos a la vez: entre un coche y el siguiente pasan de 0 a 2 segundos
            TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(0, 2001));
        }
    }

}
