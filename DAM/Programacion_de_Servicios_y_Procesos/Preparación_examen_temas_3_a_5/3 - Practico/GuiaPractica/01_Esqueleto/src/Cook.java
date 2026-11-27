import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Cocinero: prepara su plato en un tiempo aleatorio (un hilo por cocinero)
public class Cook implements Runnable {

    private final String dish;
    private final Clock clock;

    public Cook(String dish, Clock clock) {
        this.dish = dish;
        this.clock = clock;
    }

    @Override
    public void run() {
        // El nombre del personaje es el nombre del hilo que ejecuta este run()
        String name = Thread.currentThread().getName();
        try {
            System.out.printf("[%s] %s empieza a preparar %s\n", clock.now(), name, dish);
            // Tiempo aleatorio entre 1 y 3 segundos: nextInt(origen, límite) no incluye el límite
            TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 4));
            System.out.printf("[%s] %s ha terminado %s\n", clock.now(), name, dish);
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s deja %s a medias\n", clock.now(), name, dish);
        }
    }

}
