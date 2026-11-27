import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

// Jefe de cocina: da la orden de empezar y espera a que estén TODOS los platos para sacarlos a la mesa
public class HeadChef implements Runnable {

    private final CountDownLatch startSignal;
    private final CountDownLatch dishesReady;
    private final Clock clock;

    public HeadChef(CountDownLatch startSignal, CountDownLatch dishesReady, Clock clock) {
        this.startSignal = startSignal;
        this.dishesReady = dishesReady;
        this.clock = clock;
    }

    @Override
    public void run() {
        try {
            TimeUnit.SECONDS.sleep(1);
            System.out.printf("[%s] Jefe: ¡marchando la mesa 5!\n", clock.now());
            // La cuenta pasa de 1 a 0: se abren todos los await() de los cocineros a la vez
            startSignal.countDown();
            dishesReady.await();
            System.out.printf("[%s] Jefe: ¡todo listo, sale la mesa 5!\n", clock.now());
        } catch (InterruptedException e) {
            System.out.println("Jefe interrumpido");
        }
    }

}
