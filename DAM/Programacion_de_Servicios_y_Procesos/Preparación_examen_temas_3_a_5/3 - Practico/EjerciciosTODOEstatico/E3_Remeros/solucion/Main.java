import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class Main {

    private static final int ROWERS = 4;
    private static final int STROKES = 3;

    // (1) declara el objeto que espera a los ROWERS remeros; cuando estén todos, el timonel grita: System.out.println("   >>> Timonel: ¡Bogad! <<<")
    private static final CyclicBarrier stroke = new CyclicBarrier(ROWERS,
            () -> System.out.println("   >>> Timonel: ¡Bogad! <<<"));

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final Random random = new Random();

    // Muestra la hora, el nombre del hilo que lo ejecuta y el mensaje
    private static void log(String message) {
        System.out.printf("[%s] %s: %s%n", LocalTime.now().format(FORMAT), Thread.currentThread().getName(), message);
    }

    // Simula un trabajo: duerme el hilo actual entre min y max milisegundos
    private static void work(int min, int max) throws InterruptedException {
        Thread.sleep(min + random.nextInt(max - min + 1));
    }

    // Lo que hace cada remero: en cada palada se prepara y espera a los demás
    private static void row() {
        try {
            for (int i = 1; i <= STROKES; i++) {
                work(300, 1500);
                log("listo para la palada " + i);
                // (2) espera a que estén listos todos los remeros
                stroke.await();
                log("rema la palada " + i);
            }
        } catch (InterruptedException | BrokenBarrierException e) {
            log("se cae al agua");
        }
    }

    public static void main(String[] args) {
        // (3) crea y arranca los ROWERS hilos "Remero i" que ejecuten row()
        for (int i = 1; i <= ROWERS; i++) {
            new Thread(Main::row, "Remero " + i).start();
        }
    }

}
