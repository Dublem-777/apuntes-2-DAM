import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

// Llamada a un proveedor para el pedido de mañana: tarda lo que tarda en contestar
public class SupplierCall implements Callable<String> {

    private final String supplier;
    private final int millis;
    private final Clock clock;

    public SupplierCall(String supplier, int millis, Clock clock) {
        this.supplier = supplier;
        this.millis = millis;
        this.clock = clock;
    }

    // Aquí se captura la excepción para ver el mensaje cuando invokeAny() cancele a los lentos
    @Override
    public String call() {
        try {
            TimeUnit.MILLISECONDS.sleep(millis);
            System.out.printf("[%s] %s contesta\n", clock.now(), supplier);
            return supplier;
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s: llamada colgada\n", clock.now(), supplier);
            return null;
        }
    }

}
