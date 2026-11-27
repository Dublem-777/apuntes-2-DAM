import java.util.concurrent.CyclicBarrier;

public class Main {

    private static final int CLEANERS = 3;
    private static final int ROUNDS = 2;

    public static void main(String[] args) {
        Clock clock = new Clock();
        CyclicBarrier barrier = new CyclicBarrier(CLEANERS, new RoundAction(clock));
        for (int i = 1; i <= CLEANERS; i++) {
            new Thread(new Cleaner(barrier, ROUNDS, clock), "Camarero " + i).start();
        }
    }

}
