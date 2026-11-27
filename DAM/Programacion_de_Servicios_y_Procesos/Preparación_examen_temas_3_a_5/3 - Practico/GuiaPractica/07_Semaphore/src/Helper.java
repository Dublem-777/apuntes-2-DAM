// Pinche de cocina: necesita un fregadero para fregar su cacerola
public class Helper implements Runnable {

    private final Kitchen kitchen;

    public Helper(Kitchen kitchen) {
        this.kitchen = kitchen;
    }

    @Override
    public void run() {
        try {
            kitchen.wash(Thread.currentThread().getName());
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " interrumpido");
        }
    }

}
