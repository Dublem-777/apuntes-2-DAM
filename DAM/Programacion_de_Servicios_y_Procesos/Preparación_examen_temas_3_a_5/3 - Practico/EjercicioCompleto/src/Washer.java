import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

// Fregador: coge platos de la cubeta, llena el escurridor y se lo cambia al secador por uno vacío
public class Washer implements Runnable {

    private final DirtyBin dirtyBin;
    private final Exchanger<List<Integer>> exchanger;
    private final int rackSize;
    private final int racks;
    private final Clock clock;

    public Washer(DirtyBin dirtyBin, Exchanger<List<Integer>> exchanger, int rackSize, int racks, Clock clock) {
        this.dirtyBin = dirtyBin;
        this.exchanger = exchanger;
        this.rackSize = rackSize;
        this.racks = racks;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        // Su escurridor: solo lo usa él hasta que lo intercambia
        List<Integer> rack = new ArrayList<>();
        try {
            for (int r = 0; r < racks; r++) {
                while (rack.size() < rackSize) {
                    // Si la cubeta está vacía, espera dentro de take()
                    int plate = dirtyBin.take();
                    TimeUnit.MILLISECONDS.sleep(300);
                    rack.add(plate);
                    System.out.printf("[%s] %s friega el plato %d\n", clock.now(), name, plate);
                }
                System.out.printf("[%s] %s: escurridor lleno %s, se lo cambio al secador\n", clock.now(), name, rack);
                // Da el lleno y recibe el vacío: hay que GUARDAR lo que devuelve
                rack = exchanger.exchange(rack);
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s interrumpido\n", clock.now(), name);
        }
    }

}
