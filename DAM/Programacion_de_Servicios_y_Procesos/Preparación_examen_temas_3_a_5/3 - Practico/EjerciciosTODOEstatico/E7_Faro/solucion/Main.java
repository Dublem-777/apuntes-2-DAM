import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Main {

    // (1) declara la bandera lighthouseOn (empieza a true) de forma que el hilo del faro vea el cambio que haga main
    private static volatile boolean lighthouseOn = true;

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

    // Lo que hace el faro: da destellos sin parar hasta que lo apagan
    private static void blink() {
        long flashes = 0;
        // (2) mientras el faro siga encendido, suma un destello (flashes++). Sin sleep
        while (lighthouseOn) {
            flashes++;
        }
        log("apagado tras " + flashes + " destellos");
    }

    // Lo que hace el guarda: vigila el mar cada 400 ms hasta que lo interrumpen
    private static void watchSea() {
        try {
            while (true) {
                log("vigila el mar");
                Thread.sleep(400);
            }
        } catch (InterruptedException e) {
            // (3) al guarda lo han interrumpido: muestra "termina su turno"
            log("termina su turno");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread lighthouse = new Thread(Main::blink, "Faro");
        Thread guard = new Thread(Main::watchSea, "Guarda");
        lighthouse.start();
        guard.start();
        Thread.sleep(1500);
        // (4) apaga el faro con la bandera y para al guarda con una interrupción
        lighthouseOn = false;
        guard.interrupt();
        // (5) espera a que acaben los dos hilos y anuncia "Amanece"
        lighthouse.join();
        guard.join();
        log("Amanece");
    }

}
