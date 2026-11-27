import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Clock clock = new Clock();
        ExecutorService executor = Executors.newCachedThreadPool();
        List<SupplierCall> calls = new ArrayList<>();
        calls.add(new SupplierCall("Proveedor A", 3, clock));
        calls.add(new SupplierCall("Proveedor B", 1, clock));
        calls.add(new SupplierCall("Proveedor C", 2, clock));
        try {
            // Devuelve el resultado del PRIMERO que acabe bien y cancela el resto
            String result = executor.invokeAny(calls);
            System.out.printf("[%s] Encargado: nos quedamos con «%s»\n", clock.now(), result);
        } finally {
            executor.shutdown();
            executor.awaitTermination(1, TimeUnit.MINUTES);
        }
    }

}
