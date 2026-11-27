public class Main {

    private static final int WAITERS = 3;
    private static final int TABLES_EACH = 6;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        Restaurant restaurant = new Restaurant(clock);
        Thread[] waiters = new Thread[WAITERS];
        for (int i = 0; i < WAITERS; i++) {
            waiters[i] = new Thread(new Waiter(restaurant, TABLES_EACH), "Camarero " + (i + 1));
            waiters[i].start();
        }
        for (Thread waiter : waiters) {
            waiter.join();
        }
        System.out.printf("[%s] Fin del turno: %d platos rotos y %d € de propinas\n",
                clock.now(), restaurant.getBrokenPlates(), restaurant.getTips());
    }

}
