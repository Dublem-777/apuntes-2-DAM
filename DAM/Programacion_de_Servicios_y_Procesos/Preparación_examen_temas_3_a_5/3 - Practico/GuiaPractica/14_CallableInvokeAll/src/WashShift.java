import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Turno de un friegaplatos que DEVUELVE cuántos platos ha fregado (por eso es Callable y no Runnable)
public class WashShift implements Callable<Integer> {

    private final String dishwasher;
    private final Clock clock;

    public WashShift(String dishwasher, Clock clock) {
        this.dishwasher = dishwasher;
        this.clock = clock;
    }

    @Override
    public Integer call() throws InterruptedException {
        int plates = ThreadLocalRandom.current().nextInt(3, 7);
        TimeUnit.MILLISECONDS.sleep(plates * 200L);
        System.out.printf("[%s] %s ha fregado %d platos\n", clock.now(), dishwasher, plates);
        return plates;
    }

}
