import java.util.concurrent.TimeUnit;

public class Main {

    private static final int COUNTER_CAPACITY = 3;
    private static final int OPEN_SECONDS = 8;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        Counter counter = new Counter(COUNTER_CAPACITY, clock);
        Thread[] staff = {
                new Thread(new Cook(counter, clock), "Cocinero"),
                new Thread(new Rider(counter, clock), "Repartidor 1"),
                new Thread(new Rider(counter, clock), "Repartidor 2")
        };
        for (Thread person : staff) {
            person.start();
        }
        TimeUnit.SECONDS.sleep(OPEN_SECONDS);
        System.out.printf("[%s] Encargado: ¡cerramos!\n", clock.now());
        for (Thread person : staff) {
            person.interrupt();
        }
        for (Thread person : staff) {
            person.join();
        }
        System.out.printf("[%s] Hamburguesería cerrada\n", clock.now());
    }

}
