import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

// Secador: da su escurridor vacío, recibe el lleno y seca los platos
public class Dryer implements Runnable {

    private final Exchanger<List<Integer>> exchanger;
    private final int racks;
    private final Clock clock;

    public Dryer(Exchanger<List<Integer>> exchanger, int racks, Clock clock) {
        this.exchanger = exchanger;
        this.racks = racks;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        List<Integer> rack = new ArrayList<>();
        try {
            // Mismo número de intercambios que el fregador, o uno se queda esperando
            for (int r = 0; r < racks; r++) {
                rack = exchanger.exchange(rack);
                System.out.printf("[%s] %s recibe el escurridor %s\n", clock.now(), name, rack);
                for (int plate : rack) {
                    // Secar cada plato lleva un momento
                    TimeUnit.MILLISECONDS.sleep(150);
                }
                System.out.printf("[%s] %s: platos %s secos y guardados\n", clock.now(), name, rack);
                // Lo deja vacío para el próximo intercambio
                rack.clear();
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s interrumpido\n", clock.now(), name);
        }
    }

}
