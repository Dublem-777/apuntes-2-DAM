import java.util.concurrent.TimeUnit;

// Pianista: toca una canción tras otra hasta que el encargado le manda parar (interrupt)
public class Pianist implements Runnable {

    private final Clock clock;

    public Pianist(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        int songs = 0;
        // El try envuelve TODO el bucle: la interrupción saca al hilo del while
        try {
            while (!Thread.currentThread().isInterrupted()) {
                TimeUnit.SECONDS.sleep(2);
                songs++;
                System.out.printf("[%s] %s termina la canción %d\n", clock.now(), name, songs);
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s deja de tocar tras %d canciones\n", clock.now(), name, songs);
        }
    }

}
