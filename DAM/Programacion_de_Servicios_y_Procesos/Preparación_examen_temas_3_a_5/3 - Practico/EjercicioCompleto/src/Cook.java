import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Cocinero: prepara su partida, espera la apertura, cocina sus platos y luego hace el cierre por fases
public class Cook implements Runnable {

    // Lo descuenta al tener lista la partida (el encargado espera a que lleguen a 0)
    private final CountDownLatch ready;
    // Lo espera: la señal de apertura del encargado
    private final CountDownLatch open;
    private final Stoves stoves;
    private final Pass pass;
    private final ServiceStats stats;
    private final Phaser closing;
    private final String[] dishes;
    private final String[] phaseNames;
    // Cuántas fases del cierre hace antes de irse a casa
    private final int phasesToDo;
    private final Clock clock;

    public Cook(CountDownLatch ready, CountDownLatch open, Stoves stoves, Pass pass, ServiceStats stats,
                Phaser closing, String[] dishes, String[] phaseNames, int phasesToDo, Clock clock) {
        this.ready = ready;
        this.open = open;
        this.stoves = stoves;
        this.pass = pass;
        this.stats = stats;
        this.closing = closing;
        this.dishes = dishes;
        this.phaseNames = phaseNames;
        this.phasesToDo = phasesToDo;
        this.clock = clock;
        // Se registra en el Phaser al crearlo, desde el hilo principal, antes de que arranque nadie
        closing.register();
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            // 1. Apertura: prepara su partida y avisa (countDown NO espera a nadie)
            TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(500, 1501));
            System.out.printf("[%s] %s tiene lista su partida\n", clock.now(), name);
            ready.countDown();
            // Nadie cocina hasta que el encargado abra
            open.await();

            // 2. Servicio: cada plato pide número de comanda, espera fogón y va al pase
            for (String dish : dishes) {
                int order = stats.nextOrder();
                stoves.cook(name, dish, order);
                pass.put(order);
            }

            // 3. Cierre por fases: se espera a los demás cocineros en cada una
            for (int phase = 0; phase < phasesToDo; phase++) {
                TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(500, 1501));
                System.out.printf("[%s] %s termina de %s\n", clock.now(), name, phaseNames[phase]);
                if (phase == phasesToDo - 1 && phasesToDo < phaseNames.length) {
                    // Se va antes del final: cuenta como llegado y en las fases siguientes ya no le esperan
                    System.out.printf("[%s] %s se va a casa\n", clock.now(), name);
                    closing.arriveAndDeregister();
                } else {
                    closing.arriveAndAwaitAdvance();
                }
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s interrumpido\n", clock.now(), name);
        }
    }

}
