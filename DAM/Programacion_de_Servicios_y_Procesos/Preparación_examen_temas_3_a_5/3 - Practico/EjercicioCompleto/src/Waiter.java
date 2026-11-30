import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Camarero: monta mesas por rondas, espera la apertura, sirve platos del pase y los lleva al fregadero
public class Waiter implements Runnable {

    // Los camareros se esperan ENTRE ELLOS al final de cada ronda de montar mesas
    private final CyclicBarrier tables;
    private final int tableRounds;
    private final CountDownLatch ready;
    private final CountDownLatch open;
    private final Pass pass;
    private final DirtyBin dirtyBin;
    private final ServiceStats stats;
    // Cuántos platos sirve en la noche
    private final int dishes;
    private final Clock clock;

    public Waiter(CyclicBarrier tables, int tableRounds, CountDownLatch ready, CountDownLatch open,
                  Pass pass, DirtyBin dirtyBin, ServiceStats stats, int dishes, Clock clock) {
        this.tables = tables;
        this.tableRounds = tableRounds;
        this.ready = ready;
        this.open = open;
        this.pass = pass;
        this.dirtyBin = dirtyBin;
        this.stats = stats;
        this.dishes = dishes;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            // 1. Apertura: rondas de montar mesas; nadie empieza la siguiente hasta que acaben todos
            for (int round = 1; round <= tableRounds; round++) {
                TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(300, 801));
                System.out.printf("[%s] %s monta su mesa de la ronda %d\n", clock.now(), name, round);
                tables.await();
            }
            ready.countDown();
            open.await();

            // 2. Servicio: recoge del pase (espera si está vacío), sirve y lleva el plato sucio
            for (int i = 0; i < dishes; i++) {
                int order = pass.take();
                System.out.printf("[%s] %s sirve la comanda %d\n", clock.now(), name, order);
                // El cliente come: se duerme FUERA del pase y de la cubeta
                TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(300, 701));
                stats.addTip(ThreadLocalRandom.current().nextInt(0, 6));
                // Una de cada tres veces, más o menos, se le cae una copa
                if (ThreadLocalRandom.current().nextInt(3) == 0) {
                    stats.breakGlass(name);
                }
                dirtyBin.put(order);
            }
        } catch (InterruptedException | BrokenBarrierException e) {
            System.out.printf("[%s] %s: servicio roto\n", clock.now(), name);
        }
    }

}
