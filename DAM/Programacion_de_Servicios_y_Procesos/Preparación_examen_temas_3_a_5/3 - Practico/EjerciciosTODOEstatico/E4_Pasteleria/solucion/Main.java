import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Main {

    private static final int CAPACITY = 3;
    private static final int CAKES = 6;

    // Cerrojo del mostrador y número de tartas que hay en él
    private static final Object counter = new Object();
    private static int cakesOnCounter = 0;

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

    // Deja una tarta en el mostrador; si está lleno, espera
    private static void putCake(int number) throws InterruptedException {
        // (1) con el cerrojo del mostrador: mientras esté lleno, espera; después deja la tarta y avisa a los que esperan
        synchronized (counter) {
            while (cakesOnCounter == CAPACITY) {
                log("mostrador lleno, espera");
                counter.wait();
            }
            cakesOnCounter++;
            log("deja la tarta " + number + " (en el mostrador: " + cakesOnCounter + ")");
            counter.notifyAll();
        }
    }

    // Coge una tarta del mostrador; si está vacío, espera
    private static void takeCake() throws InterruptedException {
        // (2) lo mismo al revés: mientras esté vacío, espera; después coge una tarta y avisa
        synchronized (counter) {
            while (cakesOnCounter == 0) {
                log("mostrador vacío, espera");
                counter.wait();
            }
            cakesOnCounter--;
            log("coge una tarta (en el mostrador: " + cakesOnCounter + ")");
            counter.notifyAll();
        }
    }

    // Lo que hace el pastelero: hornea CAKES tartas
    private static void bake() {
        try {
            for (int i = 1; i <= CAKES; i++) {
                work(100, 300);
                putCake(i);
            }
            log("ha terminado de hornear");
        } catch (InterruptedException e) {
            log("apaga el horno");
        }
    }

    // Lo que hace cada cliente: compra amount tartas
    private static void buy(int amount) {
        try {
            for (int i = 0; i < amount; i++) {
                takeCake();
                work(1000, 2000);
            }
            log("se va con sus tartas");
        } catch (InterruptedException e) {
            log("se va sin tartas");
        }
    }

    public static void main(String[] args) {
        new Thread(Main::bake, "Pastelero").start();
        // (3) crea y arranca "Cliente 1" y "Cliente 2", que compran CAKES / 2 tartas cada uno
        for (int i = 1; i <= 2; i++) {
            new Thread(() -> buy(CAKES / 2), "Cliente " + i).start();
        }
    }

}
