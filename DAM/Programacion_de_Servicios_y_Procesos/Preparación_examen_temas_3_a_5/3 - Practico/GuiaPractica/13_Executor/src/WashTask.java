import java.util.concurrent.TimeUnit;

// Tarea: fregar un lote de platos. Es la TAREA, no el hilo: la ejecuta el hilo del pool que esté libre
public class WashTask implements Runnable {

    private final String batch;
    private final Clock clock;

    public WashTask(String batch, Clock clock) {
        this.batch = batch;
        this.clock = clock;
    }

    @Override
    public void run() {
        String thread = Thread.currentThread().getName();
        try {
            System.out.printf("[%s] %s empieza el %s\n", clock.now(), thread, batch);
            TimeUnit.SECONDS.sleep(1);
            System.out.printf("[%s] %s termina el %s\n", clock.now(), thread, batch);
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s: %s cancelado\n", clock.now(), thread, batch);
        }
    }

}
