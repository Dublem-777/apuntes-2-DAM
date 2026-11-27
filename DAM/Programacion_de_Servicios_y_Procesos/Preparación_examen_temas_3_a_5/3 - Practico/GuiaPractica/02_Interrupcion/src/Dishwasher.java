import java.util.concurrent.TimeUnit;

// Friegaplatos: friega un plato por segundo hasta que le dicen que pare
public class Dishwasher implements Runnable {

    private final Clock clock;

    public Dishwasher(Clock clock) {
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        int washed = 0;
        try {
            // Mientras nadie le haya interrumpido, sigue fregando
            while (!Thread.currentThread().isInterrupted()) {
                TimeUnit.SECONDS.sleep(1);
                washed++;
                System.out.printf("[%s] %s ha fregado el plato %d\n", clock.now(), name, washed);
            }
        } catch (InterruptedException e) {
            // La interrupción le pilla dentro de sleep(): salta la excepción y sale del bucle
            System.out.printf("[%s] %s deja de fregar tras %d platos\n", clock.now(), name, washed);
        }
    }

}
