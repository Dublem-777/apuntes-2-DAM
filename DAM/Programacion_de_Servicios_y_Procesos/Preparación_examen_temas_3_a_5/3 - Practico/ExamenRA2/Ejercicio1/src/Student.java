import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Alumno: espera la salida del profesor, hace los 3 tests y espera al resto de la clase entre test y test
public class Student implements Runnable {

    private static final int TESTS = 3;

    private final CountDownLatch startSignal;
    private final CyclicBarrier testFinished;
    private final Clock clock;

    public Student(CountDownLatch startSignal, CyclicBarrier testFinished, Clock clock) {
        this.startSignal = startSignal;
        this.testFinished = testFinished;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            System.out.printf("[%s] %s se sienta y espera la salida del profesor\n", clock.now(), name);
            startSignal.await();
            for (int test = 1; test <= TESTS; test++) {
                doTest(test);
                // Tras el último test no se espera a nadie: se entrega y se acaba
                if (test < TESTS) {
                    testFinished.await();
                }
            }
            System.out.printf("[%s] %s entrega el examen al profesor\n", clock.now(), name);
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s ha sido interrumpido y abandona el examen\n", clock.now(), name);
        } catch (BrokenBarrierException e) {
            System.out.printf("[%s] %s deja de esperar: un compañero ha abandonado\n", clock.now(), name);
        }
    }

    // Simula un test con un tiempo aleatorio entre 1 y 3 segundos (ambos incluidos)
    private void doTest(int test) throws InterruptedException {
        TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 4));
        System.out.printf("[%s] %s termina el test del tema %d\n", clock.now(), Thread.currentThread().getName(), test);
    }

}
