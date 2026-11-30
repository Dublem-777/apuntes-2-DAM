import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Fogones de la cocina: hay menos fogones que cocineros, así que como mucho N cocinan a la vez
public class Stoves {

    // Un permiso por fogón
    private final Semaphore stoves;
    private final Clock clock;

    public Stoves(int stoves, Clock clock) {
        // true = modo justo: los fogones se dan por orden de llegada
        this.stoves = new Semaphore(stoves, true);
        this.clock = clock;
    }

    public void cook(String cook, String dish, int order) throws InterruptedException {
        System.out.printf("[%s] %s espera un fogón libre\n", clock.now(), cook);
        // acquire() ANTES del try: si fallase, no hay nada que devolver
        stoves.acquire();
        try {
            System.out.printf("[%s] %s pone al fuego la comanda %d: %s (fogones libres: %d)\n",
                    clock.now(), cook, order, dish, stoves.availablePermits());
            TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(800, 1501));
        } finally {
            // Pase lo que pase, el fogón se devuelve y entra el siguiente cocinero que esperaba
            stoves.release();
        }
    }

}
