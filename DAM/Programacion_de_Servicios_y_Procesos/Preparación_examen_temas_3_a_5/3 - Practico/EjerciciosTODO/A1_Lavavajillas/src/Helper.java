import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Pinche: trae un plato sucio, lo mete en el lavavajillas y espera a que se lave para recogerlo
public class Helper implements Runnable {

    private final CyclicBarrier dishwasher;
    private final int loads;
    private final Clock clock;

    public Helper(CyclicBarrier dishwasher, int loads, Clock clock) {
        this.dishwasher = dishwasher;
        this.loads = loads;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            for (int load = 1; load <= loads; load++) {
                TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 4));
                System.out.printf("[%s] %s mete su plato (carga %d)\n", clock.now(), name, load);
                dishwasher.await();
                System.out.printf("[%s] %s recoge su plato limpio\n", clock.now(), name);
            }
        } catch (InterruptedException | BrokenBarrierException e) {
            System.out.printf("[%s] %s: el lavavajillas se ha estropeado\n", clock.now(), name);
        }
    }

}
