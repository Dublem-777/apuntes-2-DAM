import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

// Barra con pocas cafeteras: como mucho tantos camareros a la vez como cafeteras; los cafés se numeran sin cerrojo
public class CoffeeBar {

    private final Semaphore machines;
    private final AtomicInteger coffeesToday = new AtomicInteger(0);
    private final Clock clock;

    public CoffeeBar(int machines, Clock clock) {
        this.machines = new Semaphore(machines, true);
        this.clock = clock;
    }

    public void makeCoffee(String waiter) throws InterruptedException {
        machines.acquire();
        try {
            TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 3));
            int number = coffeesToday.incrementAndGet();
            System.out.printf("[%s] %s sirve el café nº %d del día\n", clock.now(), waiter, number);
        } finally {
            machines.release();
        }
    }

    public int getCoffeesToday() {
        return coffeesToday.get();
    }

}
