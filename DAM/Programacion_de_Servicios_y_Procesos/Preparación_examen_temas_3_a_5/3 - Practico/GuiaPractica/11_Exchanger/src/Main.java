import java.util.List;
import java.util.concurrent.Exchanger;

public class Main {

    private static final int TRAY_SIZE = 3;
    private static final int TRAYS = 2;

    public static void main(String[] args) {
        Clock clock = new Clock();
        // Exactamente DOS hilos comparten el Exchanger
        Exchanger<List<Integer>> exchanger = new Exchanger<>();
        new Thread(new Washer(exchanger, TRAY_SIZE, TRAYS, clock), "Fregador").start();
        new Thread(new Dryer(exchanger, TRAYS, clock), "Secador").start();
    }

}
