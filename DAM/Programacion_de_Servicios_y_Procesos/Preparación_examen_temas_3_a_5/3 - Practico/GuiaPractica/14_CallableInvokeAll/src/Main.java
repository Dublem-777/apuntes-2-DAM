import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Main {

    private static final int DISHWASHERS = 3;

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Clock clock = new Clock();
        ExecutorService executor = Executors.newFixedThreadPool(DISHWASHERS);
        List<WashShift> shifts = new ArrayList<>();
        for (int i = 1; i <= DISHWASHERS; i++) {
            shifts.add(new WashShift("Friegaplatos " + i, clock));
        }
        try {
            // Envía todas y BLOQUEA hasta que acaben todas; los Future salen en el mismo orden que la lista
            List<Future<Integer>> futures = executor.invokeAll(shifts);
            int total = 0;
            for (Future<Integer> future : futures) {
                total += future.get();
            }
            System.out.printf("[%s] Total de platos fregados: %d\n", clock.now(), total);
        } finally {
            executor.shutdown();
            executor.awaitTermination(1, TimeUnit.MINUTES);
        }
    }

}
