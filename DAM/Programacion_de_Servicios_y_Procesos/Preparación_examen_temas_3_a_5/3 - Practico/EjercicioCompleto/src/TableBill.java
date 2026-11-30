import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Cobrar una mesa: DEVUELVE el importe, por eso es Callable<Integer> y no Runnable
public class TableBill implements Callable<Integer> {

    private final int table;
    private final Clock clock;

    public TableBill(int table, Clock clock) {
        this.table = table;
        this.clock = clock;
    }

    // call() devuelve un valor y puede lanzar excepciones: el sleep no necesita try/catch
    @Override
    public Integer call() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(ThreadLocalRandom.current().nextInt(300, 701));
        int euros = ThreadLocalRandom.current().nextInt(40, 121);
        System.out.printf("[%s] %s cobra la mesa %d: %d €\n", clock.now(), Thread.currentThread().getName(), table, euros);
        return euros;
    }

}
