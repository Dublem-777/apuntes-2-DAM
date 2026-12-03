import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    private static final int BENCHES = 2;
    private static final int CYCLISTS = 7;

    // TODO 1: declara los tres objetos compartidos: la persiana del taller, los bancos de trabajo y el contador de bicis reparadas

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

    // Lo que hace el encargado: llega, abre la persiana
    private static void manager() {
        try {
            log("viene de camino");
            work(1000, 1500);
            log("sube la persiana");
            // TODO 2: abre el taller para todos los que esperan
        } catch (InterruptedException e) {
            log("hoy no abre");
        }
    }

    // Lo que hace cada ciclista: espera a que abran y a que haya banco libre
    private static void repairBike() {
        try {
            log("llega con la bici pinchada");
            // TODO 3: espera a que abran el taller
            // TODO 4: espera a que quede un banco libre
            try {
                log("le reparan la bici");
                work(500, 1200);
                // TODO 5: suma una reparación al contador y muestra "sale con la bici arreglada (reparadas hoy: N)"
            } finally {
                // TODO 6: deja el banco libre
            }
        } catch (InterruptedException e) {
            log("se va sin reparar");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        new Thread(Main::manager, "Encargado").start();
        Thread[] cyclists = new Thread[CYCLISTS];
        // TODO 7: crea y arranca los CYCLISTS hilos "Ciclista i" guardándolos en el array
        // TODO 8: espera a que terminen todos los ciclistas y muestra "Cierre: N bicis reparadas"
    }

}
