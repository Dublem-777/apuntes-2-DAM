import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Camarero que limpia una mesa por ronda; no empieza la ronda siguiente hasta que acaben todos
public class Cleaner implements Runnable {

    private final CyclicBarrier barrier;
    private final int rounds;
    private final Clock clock;

    public Cleaner(CyclicBarrier barrier, int rounds, Clock clock) {
        this.barrier = barrier;
        this.rounds = rounds;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            for (int round = 1; round <= rounds; round++) {
                TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 3));
                System.out.printf("[%s] %s ha limpiado su mesa de la ronda %d\n", clock.now(), name, round);
                // Espera a los demás; la barrera se reinicia sola para la ronda siguiente
                barrier.await();
            }
        } catch (InterruptedException | BrokenBarrierException e) {
            System.out.printf("[%s] %s: la ronda se ha roto\n", clock.now(), name);
        }
    }

}
