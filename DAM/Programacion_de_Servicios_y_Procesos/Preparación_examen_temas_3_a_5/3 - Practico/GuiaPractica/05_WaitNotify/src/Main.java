public class Main {

    private static final int PLATES = 6;
    private static final int TRAY_CAPACITY = 2;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        Tray tray = new Tray(TRAY_CAPACITY, clock);
        Thread washer = new Thread(new Washer(tray, PLATES), "Fregador");
        Thread dryer = new Thread(new Dryer(tray, PLATES, clock), "Secador");
        washer.start();
        dryer.start();
        washer.join();
        dryer.join();
        System.out.printf("[%s] Todos los platos fregados y secos\n", clock.now());
    }

}
