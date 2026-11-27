import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    private static final int DISHWASHERS = 2;
    private static final int BATCHES = 5;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        // Solo hay 2 friegaplatos (hilos) para 5 lotes (tareas): las tareas esperan en la cola
        ExecutorService executor = Executors.newFixedThreadPool(DISHWASHERS);
        for (int i = 1; i <= BATCHES; i++) {
            executor.execute(new WashTask("lote " + i, clock));
        }
        // No admite más tareas, pero termina las que ya tiene
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        System.out.printf("[%s] Todos los lotes fregados\n", clock.now());
    }

}
