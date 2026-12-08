class HiloContador extends Thread {

    private final String nombre;

    public HiloContador(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hilo " + nombre + ": " + i);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

public class Main {

    public static void main(String[] args) {
        HiloContador hilo1 = new HiloContador("Uno");
        HiloContador hilo2 = new HiloContador("Dos");
        HiloContador hilo3 = new HiloContador("Tres");

        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}

//Pregunta teórica: ¿el orden de las salidas siempre es el mismo?
//el orden de las salidas no es necesariamente el mismo porque los hilos se ejecutan concurrentemente. El planificador del sistema operativo determina cuándo se ejecuta cada uno