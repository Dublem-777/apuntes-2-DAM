import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Secador: coge los platos de la bandeja y los seca (es más lento que el fregador)
public class Dryer implements Runnable {

    private final Tray tray;
    private final int plates;
    private final Clock clock;

    public Dryer(Tray tray, int plates, Clock clock) {
        this.tray = tray;
        this.plates = plates;
        this.clock = clock;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < plates; i++) {
                int plate = tray.take();
                TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(800, 1201));
                System.out.printf("[%s] %s ha secado el plato %d\n", clock.now(), Thread.currentThread().getName(), plate);
            }
        } catch (InterruptedException e) {
            System.out.println("Secador interrumpido");
        }
    }

}
