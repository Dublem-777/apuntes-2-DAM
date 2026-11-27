import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Vehículo: entra en el parking, aparca entre 2 y 4 segundos y sale
public class Vehicle implements Runnable {

    private final Parking parking;
    private final Clock clock;

    public Vehicle(Parking parking, Clock clock) {
        this.parking = parking;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            int spot = parking.enter(name);
            System.out.printf("[%s] %s aparca en la plaza %d\n", clock.now(), name, spot);
            try {
                TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(2, 5));
            } finally {
                // Pase lo que pase mientras está aparcado, la plaza y el permiso se devuelven
                parking.leave(name, spot);
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s ha sido interrumpido\n", clock.now(), name);
        }
    }

}
