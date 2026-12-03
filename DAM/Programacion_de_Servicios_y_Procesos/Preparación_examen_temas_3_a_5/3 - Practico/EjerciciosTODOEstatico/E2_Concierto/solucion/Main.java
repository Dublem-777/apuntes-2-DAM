import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class Main {

    private static final int TECHNICIANS = 4;
    private static final int FANS = 5;

    // (1) declara el objeto compartido que hace esperar al público hasta que terminen los TECHNICIANS técnicos
    private static final CountDownLatch stageReady = new CountDownLatch(TECHNICIANS);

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

    // Lo que hace cada técnico: monta su parte y avisa de que ha terminado
    private static void setUp(String task) {
        try {
            log("monta " + task);
            work(500, 2000);
            log("ha terminado de montar " + task);
        } catch (InterruptedException e) {
            log("se ha interrumpido el montaje");
        } finally {
            // (2) avisa de que este técnico ha terminado (aunque haya fallado)
            stageReady.countDown();
        }
    }

    // Lo que hace cada fan: hace cola hasta que el escenario está listo
    private static void watch() {
        try {
            log("hace cola en la puerta");
            // (3) espera a que el escenario esté listo
            stageReady.await();
            log("entra y disfruta del concierto");
        } catch (InterruptedException e) {
            log("se va a casa");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        String[] tasks = {"las luces", "el sonido", "la batería", "las pantallas"};
        for (int i = 1; i <= FANS; i++) {
            new Thread(Main::watch, "Fan " + i).start();
        }
        for (int i = 0; i < TECHNICIANS; i++) {
            // (4) crea y arranca un hilo "Técnico i+1" que monte tasks[i] (ojo: la lambda no puede usar i)
            String task = tasks[i];
            new Thread(() -> setUp(task), "Técnico " + (i + 1)).start();
        }
        // (5) main también espera al escenario y luego anuncia "¡Empieza el concierto!"
        stageReady.await();
        log("¡Empieza el concierto!");
    }

}
