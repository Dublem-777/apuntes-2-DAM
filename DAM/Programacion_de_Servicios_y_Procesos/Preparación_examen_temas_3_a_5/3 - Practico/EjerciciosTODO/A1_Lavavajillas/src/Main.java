import java.util.concurrent.CyclicBarrier;

public class Main {

    private static final int CAPACITY = 4;
    private static final int LOADS = 2;

    public static void main(String[] args) {
        Clock clock = new Clock();
        CyclicBarrier dishwasher = new CyclicBarrier(CAPACITY, new WashCycle(clock));
        for (int i = 1; i <= CAPACITY; i++) {
            new Thread(new Helper(dishwasher, LOADS, clock), "Pinche " + i).start();
        }
    }

}
