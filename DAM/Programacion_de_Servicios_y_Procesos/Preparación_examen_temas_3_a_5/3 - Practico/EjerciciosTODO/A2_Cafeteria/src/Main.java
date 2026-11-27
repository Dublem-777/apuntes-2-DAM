public class Main {

    private static final int MACHINES = 2;
    private static final int WAITERS = 4;
    private static final int COFFEES_EACH = 2;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        CoffeeBar bar = new CoffeeBar(MACHINES, clock);
        Thread[] waiters = new Thread[WAITERS];
        for (int i = 0; i < WAITERS; i++) {
            waiters[i] = new Thread(new Waiter(bar, COFFEES_EACH), "Camarero " + (i + 1));
            waiters[i].start();
        }
        for (Thread waiter : waiters) {
            waiter.join();
        }
        System.out.printf("[%s] Cierre: %d cafés servidos\n", clock.now(), bar.getCoffeesToday());
    }

}
