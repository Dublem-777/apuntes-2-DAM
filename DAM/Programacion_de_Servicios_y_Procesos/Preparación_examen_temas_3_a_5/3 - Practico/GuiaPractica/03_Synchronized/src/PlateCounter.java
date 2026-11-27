// Contador compartido de platos fregados: solo un hilo a la vez puede tocar total
public class PlateCounter {

    private int total = 0;

    // synchronized: el hilo coge el cerrojo del objeto antes de entrar y lo suelta al salir
    public synchronized void add() {
        total++;
    }

    public synchronized int getTotal() {
        return total;
    }

}
