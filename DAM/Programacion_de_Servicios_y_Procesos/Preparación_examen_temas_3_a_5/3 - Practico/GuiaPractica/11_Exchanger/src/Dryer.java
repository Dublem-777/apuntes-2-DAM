import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

// Secador: da su bandeja vacía, recibe la llena, seca los platos y la deja vacía otra vez
public class Dryer implements Runnable {

    private final Exchanger<List<Integer>> exchanger;
    private final int trays;
    private final Clock clock;

    public Dryer(Exchanger<List<Integer>> exchanger, int trays, Clock clock) {
        this.exchanger = exchanger;
        this.trays = trays;
        this.clock = clock;
    }

    @Override
    public void run() {
        List<Integer> tray = new ArrayList<>();
        try {
            for (int t = 0; t < trays; t++) {
                tray = exchanger.exchange(tray);
                System.out.printf("[%s] Secador: recibo la bandeja %s\n", clock.now(), tray);
                for (int plate : tray) {
                    TimeUnit.MILLISECONDS.sleep(200);
                    System.out.printf("[%s] Secador: plato %d seco\n", clock.now(), plate);
                }
                tray.clear();
            }
        } catch (InterruptedException e) {
            System.out.println("Secador interrumpido");
        }
    }

}
