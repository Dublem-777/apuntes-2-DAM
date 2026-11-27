import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Cocinero: espera la orden del jefe, prepara su plato y avisa de que está listo
public class Cook implements Runnable {

    private final CountDownLatch startSignal;
    private final CountDownLatch dishesReady;
    private final Clock clock;

    public Cook(CountDownLatch startSignal, CountDownLatch dishesReady, Clock clock) {
        this.startSignal = startSignal;
        this.dishesReady = dishesReady;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            System.out.printf("[%s] %s espera la comanda\n", clock.now(), name);
            startSignal.await();
            TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 4));
            System.out.printf("[%s] %s tiene su plato listo\n", clock.now(), name);
            // Un plato menos por esperar; NO se queda esperando a los demás
            dishesReady.countDown();
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s interrumpido\n", clock.now(), name);
        }
    }

}
