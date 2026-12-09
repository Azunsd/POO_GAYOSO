import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ChatServer {
    private static final int PUERTO = 8080;
    private static final ExecutorService pool = Executors.newFixedThreadPool(10);
    private static final RoomManager roomManager = new RoomManager();

    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(PUERTO)) {
            System.out.println("ChatServer listo en puerto " + PUERTO);
            while (true) {
                Socket socket = server.accept();
                pool.execute(new ClientHandler(socket, roomManager));
            }
        } finally {
            pool.shutdown();
        }
    }
}
