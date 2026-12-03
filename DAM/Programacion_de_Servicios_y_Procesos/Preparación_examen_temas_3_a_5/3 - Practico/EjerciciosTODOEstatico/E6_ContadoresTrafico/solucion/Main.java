import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    private static final int SENSORS = 4;
    private static final int CARS_PER_SENSOR = 10_000;

    // (1) declara el contador total de coches, seguro entre hilos SIN usar synchronized
    private static final AtomicInteger totalCars = new AtomicInteger();
    private static int unsafeTotal = 0;   // contador sin proteger, solo para comparar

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

    // Lo que hace cada sensor: cuenta CARS_PER_SENSOR coches
    private static void count() {
        for (int i = 0; i < CARS_PER_SENSOR; i++) {
            // (2) suma un coche al total seguro
            totalCars.incrementAndGet();
            unsafeTotal++;
        }
        log("ha contado " + CARS_PER_SENSOR + " coches");
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] sensors = new Thread[SENSORS];
        // (3) crea y arranca los SENSORS hilos "Sensor i" que ejecuten count(), guardándolos en el array
        for (int i = 0; i < SENSORS; i++) {
            sensors[i] = new Thread(Main::count, "Sensor " + (i + 1));
            sensors[i].start();
        }
        // (4) espera a que terminen todos los sensores
        for (Thread sensor : sensors) {
            sensor.join();
        }
        log("total seguro: " + totalCars.get() + " · total sin proteger: " + unsafeTotal
                + " · esperado: " + SENSORS * CARS_PER_SENSOR);
    }

}
