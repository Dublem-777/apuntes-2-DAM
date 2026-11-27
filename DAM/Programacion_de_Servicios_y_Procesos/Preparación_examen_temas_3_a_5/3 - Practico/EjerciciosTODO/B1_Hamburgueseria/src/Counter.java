import java.util.LinkedList;
import java.util.Queue;

// Mostrador donde el cocinero deja hamburguesas y los repartidores las recogen (caben pocas)
public class Counter {

    private final Queue<Integer> burgers = new LinkedList<>();
    private final int capacity;
    private final Clock clock;

    public Counter(int capacity, Clock clock) {
        this.capacity = capacity;
        this.clock = clock;
    }

    public synchronized void put(int burger) throws InterruptedException {
        while (burgers.size() == capacity) {
            wait();
        }
        burgers.add(burger);
        System.out.printf("[%s] %s deja la hamburguesa %d (mostrador %d/%d)\n",
                clock.now(), Thread.currentThread().getName(), burger, burgers.size(), capacity);
        notifyAll();
    }

    public synchronized int take() throws InterruptedException {
        while (burgers.isEmpty()) {
            wait();
        }
        int burger = burgers.remove();
        System.out.printf("[%s] %s recoge la hamburguesa %d\n", clock.now(), Thread.currentThread().getName(), burger);
        notifyAll();
        return burger;
    }

}
