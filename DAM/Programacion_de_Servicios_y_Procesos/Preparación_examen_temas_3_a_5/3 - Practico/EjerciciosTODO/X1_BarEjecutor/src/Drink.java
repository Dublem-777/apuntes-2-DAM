import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Bebida que prepara el camarero que esté libre y que DEVUELVE su precio
public class Drink implements Callable<Double> {

    private final String name;
    private final double price;
    private final Clock clock;

    public Drink(String name, double price, Clock clock) {
        this.name = name;
        this.price = price;
        this.clock = clock;
    }

    @Override
    public Double call() throws InterruptedException {
        TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 3));
        System.out.printf("[%s] %s prepara %s (%.2f €)\n", clock.now(), Thread.currentThread().getName(), name, price);
        return price;
    }

}
