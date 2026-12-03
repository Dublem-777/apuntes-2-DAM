import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Main {

    private static final int PUMPS = 3;
    private static final int CARS = 8;

    // (1) declara el objeto compartido que deja repostar como mucho a PUMPS coches a la vez (que respete el orden de llegada)
    private static final Semaphore pumps = new Semaphore(PUMPS, true);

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

    // Lo que hace cada coche: llega, espera surtidor, reposta y se va
    private static void refuel() {
        try {
            log("llega a la gasolinera");
            // (2) espera a que quede un surtidor libre
            pumps.acquire();
            try {
                log("reposta (surtidores libres: " + pumps.availablePermits() + ")");
                work(500, 1500);
                log("termina y deja el surtidor");
            } finally {
                // (3) deja el surtidor libre pase lo que pase
                pumps.release();
            }
        } catch (InterruptedException e) {
            log("se cansa de esperar y se va");
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= CARS; i++) {
            // (4) crea y arranca un hilo llamado "Coche i" que ejecute refuel()
            new Thread(Main::refuel, "Coche " + i).start();
        }
    }

}
