import java.net.ServerSocket;
import java.net.Socket;

public class Servidor implements Runnable {
    private final int PUERTO = 12345;

    @Override
    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            while (true) {
                Socket socketCliente = serverSocket.accept();
                new Thread(new ManejoCliente(socketCliente)).start();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
