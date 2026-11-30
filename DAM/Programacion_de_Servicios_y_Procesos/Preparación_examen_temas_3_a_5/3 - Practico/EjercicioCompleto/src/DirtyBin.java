import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

// Cubeta de platos sucios junto al fregadero: los camareros dejan y el fregador coge.
// Mismo patrón que el pase, pero con ReentrantLock y DOS Condition (una por motivo de espera)
public class DirtyBin {

    private final Queue<Integer> plates = new LinkedList<>();
    private final int capacity;
    private final Clock clock;
    private final ReentrantLock lock = new ReentrantLock();
    // Aquí esperan los camareros cuando la cubeta está llena
    private final Condition notFull = lock.newCondition();
    // Aquí espera el fregador cuando la cubeta está vacía
    private final Condition notEmpty = lock.newCondition();

    public DirtyBin(int capacity, Clock clock) {
        this.capacity = capacity;
        this.clock = clock;
    }

    public void put(int plate) throws InterruptedException {
        // lock() antes del try, unlock() en el finally
        lock.lock();
        try {
            while (plates.size() == capacity) {
                System.out.printf("[%s] %s espera: la cubeta de sucios está llena\n", clock.now(), Thread.currentThread().getName());
                notFull.await();
            }
            plates.add(plate);
            System.out.printf("[%s] %s deja el plato %d en la cubeta (cubeta %d/%d)\n",
                    clock.now(), Thread.currentThread().getName(), plate, plates.size(), capacity);
            // Solo despierta al que espera para COGER
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public int take() throws InterruptedException {
        lock.lock();
        try {
            while (plates.isEmpty()) {
                notEmpty.await();
            }
            int plate = plates.remove();
            // Solo despierta a los que esperan para DEJAR
            notFull.signal();
            return plate;
        } finally {
            lock.unlock();
        }
    }

}
