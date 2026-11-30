import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

public class Alumno implements Runnable {
    private final int idAlumno;
    private final CountDownLatch alumCount;
    private final CyclicBarrier b1;
    private final CyclicBarrier b2;
    private final LocalTime hora = LocalTime.now();
    private final Random random = new Random();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");


    public Alumno(int idAlumno, CountDownLatch alumCount, CyclicBarrier b1, CyclicBarrier b2) {
        this.idAlumno = idAlumno;
        this.alumCount = alumCount;
        this.b1 = b1;
        this.b2 = b2;
    }

    public void realizarTest(int numTest) {
        int timempoAlum = 1000 + random.nextInt(2001);
        try {
            Thread.sleep(timempoAlum);
        } catch (InterruptedException e) {
            System.err.println("Error: Se ha interrrumpido la tarea del hilo.");
        }
        System.out.printf("\n[%s]-Alumno-%2d : Ha terminado el test del tema %d.", hora.format(formatter), idAlumno, numTest);
    }

    @Override
    public void run() {
        try {
            System.out.printf("\n[%s]-Alumno-%2d : Llegando al examen...", hora.format(formatter), idAlumno);
            alumCount.await();

            realizarTest(1);
            b1.await();

            realizarTest(2);
            b2.await();

            realizarTest(3);
            System.out.printf("\n[%s]-Alumno-%2d : Ha terminado el test y se lo ha entregaado al profesor.", hora.format(formatter), idAlumno);
        } catch (InterruptedException | BrokenBarrierException e) {
            System.err.println("Error: Se ha interrrumpido la tarea del hilo.");
        }
    }
}
