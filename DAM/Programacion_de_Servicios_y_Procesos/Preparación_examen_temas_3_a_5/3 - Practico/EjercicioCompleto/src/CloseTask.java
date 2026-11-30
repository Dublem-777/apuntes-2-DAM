import java.util.concurrent.TimeUnit;

// Tarea de cierre (no devuelve nada): la ejecuta el hilo del pool que esté libre
public class CloseTask implements Runnable {

    private final String task;
    private final Clock clock;

    public CloseTask(String task, Clock clock) {
        this.task = task;
        this.clock = clock;
    }

    @Override
    public void run() {
        // Con un ejecutor el hilo se llama pool-1-thread-N
        String thread = Thread.currentThread().getName();
        try {
            TimeUnit.MILLISECONDS.sleep(500);
            System.out.printf("[%s] %s: hecho «%s»\n", clock.now(), thread, task);
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s: «%s» cancelado\n", clock.now(), thread, task);
        }
    }

}
