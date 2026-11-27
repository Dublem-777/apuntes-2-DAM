import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

public class Main {

    private static final int STUDENTS = 10;

    public static void main(String[] args) {
        Clock clock = new Clock();
        // Pestillo de un solo uso: se abre con un único countDown() del profesor
        CountDownLatch startSignal = new CountDownLatch(1);
        // Una sola barrera para los dos cambios de test: se reinicia sola cada vez que se abre
        CyclicBarrier testFinished = new CyclicBarrier(STUDENTS, new TestAction(clock));

        for (int i = 1; i <= STUDENTS; i++) {
            new Thread(new Student(startSignal, testFinished, clock), String.format("Alumno %02d", i)).start();
        }
        new Thread(new Teacher(startSignal, clock), "Profesor").start();
    }

}
