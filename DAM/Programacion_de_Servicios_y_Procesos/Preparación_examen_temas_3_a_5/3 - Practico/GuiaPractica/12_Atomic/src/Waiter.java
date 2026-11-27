import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Camarero: atiende mesas, a veces rompe un plato y recibe propinas
public class Waiter implements Runnable {

    private final Restaurant restaurant;
    private final int tables;

    public Waiter(Restaurant restaurant, int tables) {
        this.restaurant = restaurant;
        this.tables = tables;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            for (int i = 0; i < tables; i++) {
                TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(100, 301));
                restaurant.addTip(ThreadLocalRandom.current().nextInt(0, 6));
                // 1 de cada 4 mesas, más o menos, se rompe un plato
                if (ThreadLocalRandom.current().nextInt(4) == 0) {
                    restaurant.breakPlate(name);
                }
            }
        } catch (InterruptedException e) {
            System.out.println(name + " interrumpido");
        }
    }

}
