public class Main {

    private static final int WASHERS = 4;
    private static final int PLATES_EACH = 100_000;

    public static void main(String[] args) throws InterruptedException {
        PlateCounter counter = new PlateCounter();
        Thread[] washers = new Thread[WASHERS];
        for (int i = 0; i < WASHERS; i++) {
            washers[i] = new Thread(new Washer(counter, PLATES_EACH), "Friegaplatos " + (i + 1));
            washers[i].start();
        }
        for (Thread washer : washers) {
            washer.join();
        }
        System.out.printf("Platos fregados: %d (esperados: %d)\n", counter.getTotal(), WASHERS * PLATES_EACH);
    }

}
