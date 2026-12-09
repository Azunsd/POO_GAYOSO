import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;

public class RobustClientHandler implements Runnable {
    private final Socket socket;
    private final RoomManager roomManager;
    private PrintWriter out;
    private String usuario;
    private String salaActual;

    public RobustClientHandler(Socket socket, RoomManager roomManager) {
        this.socket = socket;
        this.roomManager = roomManager;
    }

    public void enviarMensajeDirecto(String mensaje) {
        if (out != null) out.println(mensaje);
    }

    public String getSalaActual() { return salaActual; }

    @Override
    public void run() {
        try (Socket cliente = socket) {
            cliente.setSoTimeout(30000);
            cliente.setKeepAlive(true);
            try (BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                 PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {
                out = salida;
                out.println("Conectado. Use CONNECT usuario, JOIN sala, MSG texto, QUIT.");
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
            }
        } catch (SocketTimeoutException e) {
            System.err.println("Inactividad detectada. Cerrando conexión por timeout.");
        } catch (SocketException e) {
            System.err.println("El cliente cerró la conexión abruptamente: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        } finally {
            if (salaActual != null) roomManager.salirDeSala(salaActual, this);
            try { socket.close(); } catch (IOException ignored) {}
        }
    }

    public void notificarApagado() {
        enviarMensajeDirecto("SERVER_SHUTDOWN: el servidor se está apagando.");
    }
}
