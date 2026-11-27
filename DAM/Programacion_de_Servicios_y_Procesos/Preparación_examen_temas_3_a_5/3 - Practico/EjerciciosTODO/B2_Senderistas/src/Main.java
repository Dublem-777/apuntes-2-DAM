import java.util.concurrent.TimeUnit;

public class Main {

    private static final int STAGES = 3;

    public static void main(String[] args) throws InterruptedException {
        Clock clock = new Clock();
        RoutePhaser route = new RoutePhaser(STAGES, clock);
        new Thread(new Hiker(route, STAGES, STAGES, false, clock), "Ana").start();
        new Thread(new Hiker(route, STAGES, STAGES, false, clock), "Luis").start();
        // Marta solo hace la primera etapa
        new Thread(new Hiker(route, STAGES, 1, false, clock), "Marta").start();
        route.arriveAndDeregister();

        // Pablo llega cuando el grupo ya va por la ruta
        TimeUnit.SECONDS.sleep(3);
        new Thread(new Hiker(route, STAGES, STAGES, true, clock), "Pablo").start();
        // Rosa llega cuando ya han terminado
        TimeUnit.SECONDS.sleep(8);
        new Thread(new Hiker(route, STAGES, STAGES, true, clock), "Rosa").start();
    }

}
