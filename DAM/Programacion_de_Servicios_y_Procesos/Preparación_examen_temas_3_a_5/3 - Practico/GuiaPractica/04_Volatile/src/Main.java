import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        DishwasherMachine machine = new DishwasherMachine();
        Thread machineThread = new Thread(machine, "Lavavajillas");
        machineThread.start();

        TimeUnit.SECONDS.sleep(1);
        System.out.println("Encargado: apago el lavavajillas");
        machine.stop();
        // Sin volatile, este join() podría no acabar nunca
        machineThread.join();
        System.out.println("Fin");
    }

}
