import java.util.LinkedList;
import java.util.Queue;

// El pase: la repisa donde los cocineros dejan los platos y los camareros los recogen.
// Es un monitor con synchronized + wait/notifyAll (productor-consumidor)
public class Pass {

    // Cola FIFO de números de comanda: el primero que sale de cocina es el primero que se sirve
    private final Queue<Integer> dishes = new LinkedList<>();
    private final int capacity;
    private final Clock clock;

    public Pass(int capacity, Clock clock) {
        this.capacity = capacity;
        this.clock = clock;
    }

    // synchronized: solo un hilo a la vez toca la cola, y es OBLIGATORIO para poder llamar a wait()
    public synchronized void put(int order) throws InterruptedException {
        // while y no if: al despertar se vuelve a comprobar
        while (dishes.size() == capacity) {
            System.out.printf("[%s] %s espera: el pase está lleno\n", clock.now(), Thread.currentThread().getName());
            // Suelta el cerrojo y duerme hasta que un camarero recoja un plato
            wait();
        }
        dishes.add(order);
        System.out.printf("[%s] %s deja la comanda %d en el pase (pase %d/%d)\n",
                clock.now(), Thread.currentThread().getName(), order, dishes.size(), capacity);
        // Despierta a los camareros que esperaban porque el pase estaba vacío
        notifyAll();
    }

    public synchronized int take() throws InterruptedException {
        while (dishes.isEmpty()) {
            System.out.printf("[%s] %s espera: el pase está vacío\n", clock.now(), Thread.currentThread().getName());
            wait();
        }
        int order = dishes.remove();
        // Hay un hueco más: despierta a los cocineros que esperaban porque estaba lleno
        notifyAll();
        return order;
    }

}
