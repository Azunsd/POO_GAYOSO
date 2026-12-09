import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class RobustChatServer {
    private static final int PUERTO = 8080;
    private static final ExecutorService threadPool = Executors.newFixedThreadPool(10);
    private static final RoomManager roomManager = new RoomManager();
    private static final Set<RobustClientHandler> clientes = ConcurrentHashMap.newKeySet();
    private static volatile boolean ejecutando = true;
    private static ServerSocket serverSocket;

    public static void main(String[] args) throws IOException {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nIniciando apagado controlado del servidor...");
            ejecutando = false;
            for (RobustClientHandler cliente : clientes) {
                cliente.notificarApagado();
            }
            if (serverSocket != null) {
                try { serverSocket.close(); } catch (IOException ignored) {}
            }
            threadPool.shutdown();
            try {
                if (!threadPool.awaitTermination(3, TimeUnit.SECONDS)) {
                    threadPool.shutdownNow();
                }
            } catch (InterruptedException e) {
                threadPool.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }));

        try (ServerSocket server = new ServerSocket(PUERTO)) {
            serverSocket = server;
            System.out.println("Servidor robusto listo en puerto " + PUERTO);
            while (ejecutando) {
                try {
                    Socket socket = server.accept();
                    RobustClientHandler handler = new RobustClientHandler(socket, roomManager);
                    clientes.add(handler);
                    threadPool.execute(() -> {
                        try { handler.run(); }
                        finally { clientes.remove(handler); }
                    });
                } catch (SocketException e) {
                    if (ejecutando) throw e;
                }
            }
        } finally {
            threadPool.shutdown();
        }
    }
}
