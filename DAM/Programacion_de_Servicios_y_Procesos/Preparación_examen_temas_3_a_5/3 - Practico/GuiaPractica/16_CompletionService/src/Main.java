import java.util.concurrent.CompletionService;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Clock clock = new Clock();
        ExecutorService executor = Executors.newCachedThreadPool();
        CompletionService<String> kitchen = new ExecutorCompletionService<>(executor);
        // Se piden en este orden, pero cada una tarda distinto
        kitchen.submit(new Order("paella", 3));
        kitchen.submit(new Order("ensalada", 1));
        kitchen.submit(new Order("filete", 2));
        try {
            for (int i = 0; i < 3; i++) {
                // take() da el Future del que TERMINE antes (espera si aún no ha acabado ninguno)
                String dish = kitchen.take().get();
                System.out.printf("[%s] Camarero: sale a la mesa %s\n", clock.now(), dish);
            }
        } finally {
            executor.shutdown();
            executor.awaitTermination(1, TimeUnit.MINUTES);
        }
    }

}
