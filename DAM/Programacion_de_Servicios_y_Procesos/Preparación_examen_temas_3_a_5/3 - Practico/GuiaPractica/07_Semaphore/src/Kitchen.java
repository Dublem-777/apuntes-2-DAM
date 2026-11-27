import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Cocina con pocos fregaderos: el semáforo deja fregar a la vez como mucho a tantos pinches como fregaderos
public class Kitchen {

    private final Semaphore sinks;
    private final Clock clock;

    public Kitchen(int sinks, Clock clock) {
        // true = justo: los fregaderos se dan en el orden en que llegaron los pinches
        this.sinks = new Semaphore(sinks, true);
        this.clock = clock;
    }

    public void wash(String helper) throws InterruptedException {
        System.out.printf("[%s] %s espera un fregadero libre\n", clock.now(), helper);
        sinks.acquire();
        try {
            System.out.printf("[%s] %s empieza a fregar (fregaderos libres: %d)\n",
                    clock.now(), helper, sinks.availablePermits());
            TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 3));
            System.out.printf("[%s] %s deja el fregadero\n", clock.now(), helper);
        } finally {
            // Pase lo que pase, el fregadero se devuelve
            sinks.release();
        }
    }

}
