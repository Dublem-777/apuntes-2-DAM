import java.util.concurrent.TimeUnit;

public class Main {

    private static final int KITCHEN_SECONDS = 3;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        Thread[] dishwashers = {
                new Thread(new Dishwasher(clock), "Friegaplatos 1"),
                new Thread(new Dishwasher(clock), "Friegaplatos 2")
        };
        for (Thread dishwasher : dishwashers) {
            dishwasher.start();
        }

        // El encargado deja trabajar unos segundos y manda parar a todos
        TimeUnit.SECONDS.sleep(KITCHEN_SECONDS);
        System.out.printf("[%s] Encargado: ¡se cierra la cocina!\n", clock.now());
        for (Thread dishwasher : dishwashers) {
            dishwasher.interrupt();
        }
        for (Thread dishwasher : dishwashers) {
            dishwasher.join();
        }
        System.out.printf("[%s] Cocina cerrada\n", clock.now());
    }

}
