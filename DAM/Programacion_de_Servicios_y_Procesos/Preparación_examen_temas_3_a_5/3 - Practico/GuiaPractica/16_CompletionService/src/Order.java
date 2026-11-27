import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

// Comanda que tarda un tiempo en cocinarse y devuelve el plato terminado
public class Order implements Callable<String> {

    private final String dish;
    private final int seconds;

    public Order(String dish, int seconds) {
        this.dish = dish;
        this.seconds = seconds;
    }

    @Override
    public String call() throws InterruptedException {
        TimeUnit.SECONDS.sleep(seconds);
        return dish;
    }

}
