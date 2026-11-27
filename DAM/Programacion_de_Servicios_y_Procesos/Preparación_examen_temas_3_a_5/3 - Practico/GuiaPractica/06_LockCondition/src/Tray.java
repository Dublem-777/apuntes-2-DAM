import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

// La misma bandeja, pero con un cerrojo explícito y DOS colas de espera (una por motivo)
public class Tray {

    private final Queue<Integer> plates = new LinkedList<>();
    private final int capacity;
    private final Clock clock;
    private final ReentrantLock lock = new ReentrantLock();
    // Aquí esperan los que quieren dejar plato (bandeja llena)
    private final Condition notFull = lock.newCondition();
    // Aquí esperan los que quieren coger plato (bandeja vacía)
    private final Condition notEmpty = lock.newCondition();

    public Tray(int capacity, Clock clock) {
        this.capacity = capacity;
        this.clock = clock;
    }

    public void put(int plate) throws InterruptedException {
        lock.lock();
        try {
            while (plates.size() == capacity) {
                System.out.printf("[%s] %s espera: la bandeja está llena\n", clock.now(), Thread.currentThread().getName());
                notFull.await();
            }
            plates.add(plate);
            System.out.printf("[%s] %s deja el plato %d (bandeja %d/%d)\n",
                    clock.now(), Thread.currentThread().getName(), plate, plates.size(), capacity);
            // Solo despierta a los que esperan para COGER
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public int take() throws InterruptedException {
        lock.lock();
        try {
            while (plates.isEmpty()) {
                System.out.printf("[%s] %s espera: la bandeja está vacía\n", clock.now(), Thread.currentThread().getName());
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
