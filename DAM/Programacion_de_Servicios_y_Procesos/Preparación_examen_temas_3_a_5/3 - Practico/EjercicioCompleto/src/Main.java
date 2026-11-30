import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletionService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Exchanger;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

// El hilo principal hace de ENCARGADO: crea todo lo compartido, arranca a todos y coordina la noche
public class Main {

    private static final int STOVES = 2;
    private static final int PASS_CAPACITY = 2;
    private static final int BIN_CAPACITY = 2;
    private static final int WAITERS = 2;
    private static final int TABLE_ROUNDS = 2;
    private static final int RACK_SIZE = 3;
    private static final int TABLES = 3;
    private static final String[][] MENUS = {
            {"tortilla", "gazpacho"},
            {"paella", "ensalada"},
            {"filete", "flan"}
    };
    private static final String[] CLOSING_PHASES = {"recoger la partida", "limpiar los fogones", "apagar el gas"};

    // throws: join(), await() de los latch y get() de los Future pueden lanzarlas
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Clock clock = new Clock();

        // ---- Cuentas de la noche: cuántos platos hay que mover ----
        int cooks = MENUS.length;
        int totalDishes = 0;
        for (String[] menu : MENUS) {
            totalDishes += menu.length;
        }
        int dishesPerWaiter = totalDishes / WAITERS;
        int racks = totalDishes / RACK_SIZE;

        // ---- Todo lo compartido se crea UNA vez aquí y se pasa por el constructor ----
        ServiceStats stats = new ServiceStats(clock);
        Stoves stoves = new Stoves(STOVES, clock);
        Pass pass = new Pass(PASS_CAPACITY, clock);
        DirtyBin dirtyBin = new DirtyBin(BIN_CAPACITY, clock);
        // El encargado espera a que estén listos TODOS: cocineros + camareros
        CountDownLatch ready = new CountDownLatch(cooks + WAITERS);
        // Señal de apertura: la da una sola persona, el encargado
        CountDownLatch open = new CountDownLatch(1);
        // Exactamente los WAITERS camareros hacen await() en cada ronda
        CyclicBarrier tables = new CyclicBarrier(WAITERS, new TableRound(clock));
        KitchenPhaser closing = new KitchenPhaser(CLOSING_PHASES, clock);
        Exchanger<List<Integer>> exchanger = new Exchanger<>();

        // ---- Hilos que funcionan toda la noche ----
        Extractor extractor = new Extractor(clock);
        Thread extractorThread = new Thread(extractor, "Campana");
        Thread pianist = new Thread(new Pianist(clock), "Pianista");
        extractorThread.start();
        pianist.start();

        // ---- Un hilo por personaje ----
        Thread[] cookThreads = new Thread[cooks];
        for (int i = 0; i < cooks; i++) {
            // El último cocinero solo hace la primera fase del cierre y se va
            int phasesToDo = (i == cooks - 1) ? 1 : CLOSING_PHASES.length;
            cookThreads[i] = new Thread(new Cook(ready, open, stoves, pass, stats, closing,
                    MENUS[i], CLOSING_PHASES, phasesToDo, clock), "Cocinero " + (i + 1));
        }
        Thread[] waiterThreads = new Thread[WAITERS];
        for (int i = 0; i < WAITERS; i++) {
            waiterThreads[i] = new Thread(new Waiter(tables, TABLE_ROUNDS, ready, open, pass, dirtyBin,
                    stats, dishesPerWaiter, clock), "Camarero " + (i + 1));
        }
        Thread washer = new Thread(new Washer(dirtyBin, exchanger, RACK_SIZE, racks, clock), "Fregador");
        Thread dryer = new Thread(new Dryer(exchanger, racks, clock), "Secador");

        // start() en un bucle aparte de los join()
        for (Thread cook : cookThreads) {
            cook.start();
        }
        for (Thread waiter : waiterThreads) {
            waiter.start();
        }
        washer.start();
        dryer.start();
        // Todos los cocineros ya están registrados en el Phaser: el principal se quita
        closing.arriveAndDeregister();

        // ---- Apertura ----
        // El encargado espera a que los 5 hayan hecho countDown()
        ready.await();
        System.out.printf("[%s] Encargado: todo listo, ¡abrimos!\n", clock.now());
        open.countDown();

        // ---- Fin del servicio ----
        for (Thread waiter : waiterThreads) {
            waiter.join();
        }
        System.out.printf("[%s] Encargado: último plato servido, se acaba la música\n", clock.now());
        pianist.interrupt();
        pianist.join();

        // Esperar a que acaben fregador, secador y el cierre de los cocineros
        washer.join();
        dryer.join();
        for (Thread cook : cookThreads) {
            cook.join();
        }
        System.out.printf("[%s] Encargado: apago la campana\n", clock.now());
        extractor.stop();
        extractorThread.join();

        // ---- Cuentas y recados del cierre (Tema 8) ----
        // 2 hilos para todas las tareas: se reutilizan
        ExecutorService fixedPool = Executors.newFixedThreadPool(2);
        // Para invokeAny y CompletionService todas las tareas tienen que ir a la vez
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        try {
            // execute(): tareas sin resultado, vuelve al momento
            fixedPool.execute(new CloseTask("apagar las luces del comedor", clock));
            fixedPool.execute(new CloseTask("bajar la persiana", clock));
            fixedPool.execute(new CloseTask("sacar la basura", clock));

            // invokeAll(): cobra todas las mesas y BLOQUEA hasta que acaben; Future en el mismo orden
            List<TableBill> bills = new ArrayList<>();
            for (int table = 1; table <= TABLES; table++) {
                bills.add(new TableBill(table, clock));
            }
            int cash = 0;
            for (Future<Integer> bill : fixedPool.invokeAll(bills)) {
                cash += bill.get();
            }
            System.out.printf("[%s] Encargado: caja de las mesas %d €\n", clock.now(), cash);

            // invokeAny(): basta el primer proveedor que conteste; a los demás los cancela
            List<SupplierCall> calls = new ArrayList<>();
            calls.add(new SupplierCall("Proveedor A", 1500, clock));
            calls.add(new SupplierCall("Proveedor B", 500, clock));
            calls.add(new SupplierCall("Proveedor C", 1000, clock));
            String supplier = cachedPool.invokeAny(calls);
            System.out.printf("[%s] Encargado: el pedido de mañana se lo hacemos a %s\n", clock.now(), supplier);

            // CompletionService: cada empleado se va según llega SU taxi, no en el orden en que se pidieron
            CompletionService<String> taxis = new ExecutorCompletionService<>(cachedPool);
            taxis.submit(new Taxi("Cocinero 1", 1200));
            taxis.submit(new Taxi("Camarero 1", 400));
            taxis.submit(new Taxi("Fregador", 800));
            for (int i = 0; i < 3; i++) {
                String employee = taxis.take().get();
                System.out.printf("[%s] %s se va en su taxi\n", clock.now(), employee);
            }

            System.out.printf("[%s] Resumen: %d comandas · %d copas rotas · %d € de propinas · %d € en caja\n",
                    clock.now(), stats.getOrders(), stats.getBrokenGlasses(), stats.getTips(), cash);
        } finally {
            // Sin shutdown() los hilos de los pools siguen vivos y el programa no acaba
            fixedPool.shutdown();
            cachedPool.shutdown();
            fixedPool.awaitTermination(1, TimeUnit.MINUTES);
            cachedPool.awaitTermination(1, TimeUnit.MINUTES);
        }
        System.out.printf("[%s] Encargado: restaurante cerrado\n", clock.now());
    }

}
