import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Repartidor: recoge una hamburguesa, la lleva (tarda) y vuelve a por otra
public class Rider implements Runnable {

    private final Counter counter;
    private final Clock clock;

    public Rider(Counter counter, Clock clock) {
        this.counter = counter;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            while (!Thread.currentThread().isInterrupted()) {
                int burger = counter.take();
                TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(3, 6));
                System.out.printf("[%s] %s ha entregado la hamburguesa %d\n", clock.now(), name, burger);
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s termina su turno\n", clock.now(), name);
        }
    }

}
