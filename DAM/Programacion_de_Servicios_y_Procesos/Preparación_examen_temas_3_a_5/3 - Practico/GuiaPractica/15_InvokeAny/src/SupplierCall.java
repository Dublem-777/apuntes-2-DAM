import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

// Llamada a un proveedor de platos: tarda lo que tarda en contestar
public class SupplierCall implements Callable<String> {

    private final String supplier;
    private final int seconds;
    private final Clock clock;

    public SupplierCall(String supplier, int seconds, Clock clock) {
        this.supplier = supplier;
        this.seconds = seconds;
        this.clock = clock;
    }

    @Override
    public String call() {
        try {
            TimeUnit.SECONDS.sleep(seconds);
            System.out.printf("[%s] %s contesta\n", clock.now(), supplier);
            return supplier + " trae 50 platos";
        } catch (InterruptedException e) {
            // invokeAny() cancela (interrumpe) a los que no han llegado a tiempo
            System.out.printf("[%s] %s: llamada colgada\n", clock.now(), supplier);
            return null;
        }
    }

}
