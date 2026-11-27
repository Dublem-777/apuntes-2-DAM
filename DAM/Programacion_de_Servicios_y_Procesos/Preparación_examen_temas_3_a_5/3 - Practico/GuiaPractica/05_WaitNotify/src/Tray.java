import java.util.LinkedList;
import java.util.Queue;

// Bandeja con sitio limitado (monitor): el fregador deja platos y el secador los coge
public class Tray {

    private final Queue<Integer> plates = new LinkedList<>();
    private final int capacity;
    private final Clock clock;

    public Tray(int capacity, Clock clock) {
        this.capacity = capacity;
        this.clock = clock;
    }

    // Deja un plato; si la bandeja está llena, espera (soltando el cerrojo) a que el secador coja uno
    public synchronized void put(int plate) throws InterruptedException {
        while (plates.size() == capacity) {
            System.out.printf("[%s] %s espera: la bandeja está llena\n", clock.now(), Thread.currentThread().getName());
            wait();
        }
        plates.add(plate);
        System.out.printf("[%s] %s deja el plato %d (bandeja %d/%d)\n",
                clock.now(), Thread.currentThread().getName(), plate, plates.size(), capacity);
        notifyAll();
    }

    // Coge un plato; si la bandeja está vacía, espera a que el fregador deje uno
    public synchronized int take() throws InterruptedException {
        while (plates.isEmpty()) {
            System.out.printf("[%s] %s espera: la bandeja está vacía\n", clock.now(), Thread.currentThread().getName());
            wait();
        }
        int plate = plates.remove();
        notifyAll();
        return plate;
    }

}
