import java.util.concurrent.TimeUnit;

// Cocinero: hace una hamburguesa cada segundo y la deja en el mostrador
public class Cook implements Runnable {

    private final Counter counter;
    private final Clock clock;

    public Cook(Counter counter, Clock clock) {
        this.counter = counter;
        this.clock = clock;
    }

    @Override
    public void run() {
        int burger = 0;
        try {
            while (!Thread.currentThread().isInterrupted()) {
                TimeUnit.SECONDS.sleep(1);
                burger++;
                counter.put(burger);
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s apaga la plancha\n", clock.now(), Thread.currentThread().getName());
        }
    }

}
