import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final RoomManager roomManager;
    private PrintWriter out;
    private String usuario;
    private String salaActual;

    public ClientHandler(Socket socket, RoomManager roomManager) {
        this.socket = socket;
        this.roomManager = roomManager;
    }

    public void enviarMensajeDirecto(String mensaje) {
        if (out != null) {
            out.println(mensaje);
        }
    }

    @Override
    public void run() {
        try (Socket cliente = socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {
            out = salida;
            String linea;
            while ((linea = in.readLine()) != null) {
                String[] partes = linea.trim().split("\\s+", 2);
                String comando = partes[0].toUpperCase();
                String argumento = partes.length > 1 ? partes[1] : "";

                switch (comando) {
                    case "CONNECT":
                        usuario = argumento;
                        out.println("200 OK " + usuario);
                        break;
                    case "JOIN":
                        if (argumento.isEmpty()) {
                            out.println("ERROR: uso JOIN <sala>");
                            break;
                        }
                        if (salaActual != null) roomManager.salirDeSala(salaActual, this);
                        salaActual = argumento;
                        roomManager.unirseASala(salaActual, this);
                        out.println("JOINED " + salaActual);
                        break;
                    case "MSG":
                        if (salaActual == null || argumento.isEmpty()) {
                            out.println("ERROR: primero JOIN y luego MSG <texto>");
                        } else {
                            roomManager.broadcast(salaActual,
                                "BROADCAST [" + usuario + "]: " + argumento, this);
                            out.println("ENVIADO");
                        }
                        break;
                    case "QUIT":
                        out.println("BYE");
                        return;
                    default:
                        out.println("ERROR: comando desconocido");
                }
            }
        } catch (IOException e) {
            System.err.println("Cliente desconectado: " + e.getMessage());
        } finally {
            if (salaActual != null) roomManager.salirDeSala(salaActual, this);
        }
    }
}
