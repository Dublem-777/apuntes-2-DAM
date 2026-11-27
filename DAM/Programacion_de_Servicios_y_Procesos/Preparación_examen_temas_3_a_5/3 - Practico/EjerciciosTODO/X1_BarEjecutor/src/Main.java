import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Main {

    private static final int WAITERS = 2;

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Clock clock = new Clock();
        ExecutorService waiters = Executors.newFixedThreadPool(WAITERS);
        List<Future<Double>> bill = new ArrayList<>();
        try {
            bill.add(waiters.submit(new Drink("un café", 1.20, clock)));
            bill.add(waiters.submit(new Drink("una caña", 1.80, clock)));
            bill.add(waiters.submit(new Drink("un zumo", 2.50, clock)));
            bill.add(waiters.submit(new Drink("un té", 1.50, clock)));
            System.out.printf("[%s] Mesa 3: comanda enviada, esperando las bebidas\n", clock.now());
            double total = 0;
            for (Future<Double> drink : bill) {
                total += drink.get();
            }
            System.out.printf("[%s] Mesa 3: la cuenta son %.2f €\n", clock.now(), total);
        } finally {
            waiters.shutdown();
            waiters.awaitTermination(1, TimeUnit.MINUTES);
        }
    }

}
