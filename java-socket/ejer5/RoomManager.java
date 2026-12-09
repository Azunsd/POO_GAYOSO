import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class RoomManager {
    // Mapa concurrente: NombreSala -> Lista de Manejadores de Clientes
    private final Map<String, List<RobustClientHandler>> salas = new ConcurrentHashMap<>();

    public void unirseASala(String nombreSala, RobustClientHandler cliente) {
        salas.computeIfAbsent(nombreSala, k -> new CopyOnWriteArrayList<>()).add(cliente);
    }

    public void salirDeSala(String nombreSala, RobustClientHandler cliente) {
        List<RobustClientHandler> miembros = salas.get(nombreSala);
        if (miembros != null) {
            miembros.remove(cliente);
            if (miembros.isEmpty()) salas.remove(nombreSala, miembros);
        }
    }

    public void broadcast(String nombreSala, String mensaje, RobustClientHandler emisor) {
        List<RobustClientHandler> miembros = salas.get(nombreSala);
        if (miembros != null) {
            for (RobustClientHandler miembro : miembros) {
                if (miembro != emisor) { 
                    miembro.enviarMensajeDirecto(mensaje);
                }
            }
        }
    }
}
