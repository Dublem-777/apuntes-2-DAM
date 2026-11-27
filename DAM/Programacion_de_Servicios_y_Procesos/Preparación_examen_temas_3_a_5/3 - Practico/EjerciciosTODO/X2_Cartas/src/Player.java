import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Exchanger;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

// Jugador: espera la señal del crupier y en cada ronda cambia una carta con el otro jugador
public class Player implements Runnable {

    private final CountDownLatch dealerSignal;
    private final Exchanger<String> table;
    private final String[] cards;
    private final Clock clock;

    public Player(CountDownLatch dealerSignal, Exchanger<String> table, String[] cards, Clock clock) {
        this.dealerSignal = dealerSignal;
        this.table = table;
        this.cards = cards;
        this.clock = clock;
    }

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        try {
            dealerSignal.await();
            for (String card : cards) {
                TimeUnit.SECONDS.sleep(ThreadLocalRandom.current().nextInt(1, 3));
                System.out.printf("[%s] %s ofrece %s\n", clock.now(), name, card);
                String received = table.exchange(card);
                System.out.printf("[%s] %s recibe %s\n", clock.now(), name, received);
            }
        } catch (InterruptedException e) {
            System.out.printf("[%s] %s se levanta de la mesa\n", clock.now(), name);
        }
    }

}
