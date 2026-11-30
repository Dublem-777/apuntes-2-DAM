import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

// Taxi pedido para un empleado: devuelve a quién recoge cuando llega
public class Taxi implements Callable<String> {

    private final String employee;
    private final int millis;

    public Taxi(String employee, int millis) {
        this.employee = employee;
        this.millis = millis;
    }

    @Override
    public String call() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(millis);
        return employee;
    }

}
