import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

public class Main {
    private static final int NUM_ALUM = 10;

    static void main() {
        Random random = new Random();
        LocalTime hora = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        CountDownLatch examen = new CountDownLatch(1);
        CyclicBarrier b1 = new CyclicBarrier(NUM_ALUM, () -> {
            System.out.println("\n\n\tComenzando el test del tema 2.");
        });
        CyclicBarrier b2 = new CyclicBarrier(NUM_ALUM, () -> {
            System.out.println("\n\n\tComenzado el test del tema 3.");
        });

        for (int i = 1; i <= NUM_ALUM; i++) {
            new Thread(new Alumno(i, examen, b1, b2)).start();
        }


        try {
            int timepoProf = 2000 + random.nextInt(2001);
            Thread.sleep(timepoProf);
            System.out.printf("\n[%s]-Profesor: Comineza el examen.\n", hora.format(formatter));
            System.out.println("\n\tComineza el test del tema 1.");
            examen.countDown();
        } catch (InterruptedException e) {
            System.err.println("Error: El hilo ha sido interrumpido.");
        }
    }
}