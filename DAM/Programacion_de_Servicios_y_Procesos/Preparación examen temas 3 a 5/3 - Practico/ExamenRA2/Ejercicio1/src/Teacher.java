import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Profesor: tarda entre 2 y 4 segundos en dar la salida y abre el pestillo para todos los alumnos
public class Teacher implements Runnable {

    private final CountDownLatch startSignal;
    private final Clock clock;

    public Teacher(CountDownLatch startSignal, Clock clock) {
        this.startSignal = startSignal;
        this.clock = clock;
    }

    @Override
    public void run() {
        try {
            System.out.printf("[%s] Profesor: preparando el examen...\n", clock.now());
            TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(2, 5));
            System.out.printf("[%s] ===== Profesor: ¡Pueden comenzar! Test del tema 1 =====\n", clock.now());
            // Un solo countDown() pone el contador a 0 y despierta a todos los alumnos a la vez
            startSignal.countDown();
        } catch (InterruptedException e) {
            System.out.printf("[%s] Profesor interrumpido: no se da la salida\n", clock.now());
        }
    }

}
