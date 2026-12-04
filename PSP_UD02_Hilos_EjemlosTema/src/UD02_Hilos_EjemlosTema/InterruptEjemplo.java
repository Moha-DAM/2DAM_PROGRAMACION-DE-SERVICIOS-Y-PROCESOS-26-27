package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 4: INTERRUPCIÓN DE UN HILO CON interrupt() (diapositiva 17)
 * (La diapositiva tiene "// El hilo hace algo" vacío: este ejemplo lo completa)
 *
 * - t.interrupt() avisa al hilo de que debe parar.
 * - Si el hilo está en sleep() o wait(), salta una InterruptedException.
 * - En el catch, el programador decide qué hacer (normalmente, terminar).
 * - isInterrupted() devuelve true si el hilo ha recibido la interrupción.
 */
public class InterruptEjemplo {

    // main lanza la excepción (throws) para no llenar el código de try/catch
    public static void main(String[] args) throws InterruptedException {

        Trabajador t = new Trabajador();
        t.start();

        Thread.sleep(3500); // dejamos trabajar al hilo 3,5 segundos

        System.out.println("main: interrumpo el hilo");
        t.interrupt();
    }
}

class Trabajador extends Thread {

    @Override
    public void run() {
        try {
            int i = 1;
            while (!isInterrupted()) {
                // El hilo hace algo
                System.out.println("Trabajando... " + i);
                i++;
                Thread.sleep(1000); // si llega interrupt() aquí, salta la excepción
            }
        } catch (InterruptedException e) {
            // Esto se ejecuta cuando el hilo es interrumpido
            System.out.println("Me han interrumpido: termino el hilo");
        }
    }
}
