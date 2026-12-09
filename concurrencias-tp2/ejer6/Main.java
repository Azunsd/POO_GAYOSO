import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class TareaSumadora implements Callable<Integer> {

    private final int numero;

    public TareaSumadora(int numero) {
        this.numero = numero;
    }

    @Override
    public Integer call() throws Exception {
        int suma = 0;

        for (int i = 0; i <= numero; i++) {
            suma += i;
            Thread.sleep(10); 
        }

        System.out.println("Suma de " + numero + " calculada.");
        return suma;
    }
}

public class Main {

    public static void main(String[] args)
            throws InterruptedException, ExecutionException {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        try {
            Future<Integer> futuro1 = executor.submit(new TareaSumadora(10));
            Future<Integer> futuro2 = executor.submit(new TareaSumadora(20));
            Future<Integer> futuro3 = executor.submit(new TareaSumadora(30));

            
            System.out.println("Resultado 1: " + futuro1.get());
            System.out.println("Resultado 2: " + futuro2.get());
            System.out.println("Resultado 3: " + futuro3.get());

        } finally {
            executor.shutdown();
        }
    }
}


//¿cuál es la ventaja de ExecutorService sobre new Thread()
//ExecutorService facilita la administración de múltiples tareas, permite reutilizar hilos y controlar cuántos se ejecutan simultáneamente. Además, permite obtener resultados mediante Future, algo que no ofrece directamente Thread.