public class Command {
    private final String nombre;
    private final String argumento;

    public Command(String nombre, String argumento) {
        this.nombre = nombre;
        this.argumento = argumento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getArgumento() {
        return argumento;
    }
}
