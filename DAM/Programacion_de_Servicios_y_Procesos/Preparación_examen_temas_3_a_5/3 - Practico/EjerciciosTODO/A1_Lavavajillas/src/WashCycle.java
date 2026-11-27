import java.util.concurrent.TimeUnit;

// Lavado: lo ejecuta el último pinche que llena el lavavajillas, justo antes de abrir la barrera
public class WashCycle implements Runnable {

    private final Clock clock;
    private int load = 0;

    public WashCycle(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        load++;
        System.out.printf("[%s] Lavavajillas lleno: lavando la carga %d...\n", clock.now(), load);
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            System.out.println("Lavado interrumpido");
        }
        System.out.printf("[%s] Carga %d limpia: se abre el lavavajillas\n", clock.now(), load);
    }

}
