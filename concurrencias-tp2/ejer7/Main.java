import java.util.concurrent.CountDownLatch;

class TareaInicial extends Thread {

    private final CountDownLatch latch;
    private final String nombre;

    public TareaInicial(CountDownLatch latch, String nombre) {
        this.latch = latch;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            System.out.println("Tarea " + nombre + " iniciando su trabajo...");

            Thread.sleep((long) (Math.random() * 2000));

            System.out.println("Tarea " + nombre + " ha terminado.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } finally {
            latch.countDown();
        }
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {
        int numeroDeTareas = 3;

        CountDownLatch latch = new CountDownLatch(numeroDeTareas);

        for (int i = 1; i <= numeroDeTareas; i++) {
            new TareaInicial(latch, "Tarea-" + i).start();
        }

        System.out.println("Hilo principal esperando a que las tareas terminen...");

        latch.await();

        System.out.println("Todas las tareas han terminado. Hilo principal continuando.");
    }
}

//¿cuándo es más útil CountDownLatch que Thread.join()?
//CountDownLatch es más útil cuando necesitamos esperar a que varias tareas o eventos se completen antes de continuar. Permite coordinar varios hilos mediante un contador compartido y esperar a que llegue a cero utilizando una única llamada a await().