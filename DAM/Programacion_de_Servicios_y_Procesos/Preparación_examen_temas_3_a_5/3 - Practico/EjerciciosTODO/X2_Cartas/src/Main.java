import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        CountDownLatch dealerSignal = new CountDownLatch(1);
        Exchanger<String> table = new Exchanger<>();
        new Thread(new Player(dealerSignal, table, new String[]{"el as de oros", "el rey de copas"}, clock), "Jugador A").start();
        new Thread(new Player(dealerSignal, table, new String[]{"el tres de bastos", "la sota de espadas"}, clock), "Jugador B").start();
        TimeUnit.SECONDS.sleep(1);
        System.out.printf("[%s] Crupier: ¡empieza la partida!\n", clock.now());
        dealerSignal.countDown();
    }

}
