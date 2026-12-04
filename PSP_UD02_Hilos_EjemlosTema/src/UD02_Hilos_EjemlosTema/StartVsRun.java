package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 2: ¿START() O RUN()? (diapositiva 10)
 * (Las diapositivas no traen código: este ejemplo es nuevo)
 *
 * - Si llamamos a run() directamente, NO se crea ningún hilo:
 *   el código se ejecuta en el hilo main, de forma secuencial.
 * - Si llamamos a start(), se crea un hilo nuevo y este llama a run():
 *   los hilos se ejecutan a la vez y la salida se mezcla.
 */
public class StartVsRun {

    public static void main(String[] args) {

        System.out.println("=== 1) Llamando a run(): NO se crean hilos ===");
        Contador c1 = new Contador("A");
        Contador c2 = new Contador("B");
        c1.run(); // se ejecuta en el hilo main
        c2.run(); // no empieza hasta que termina c1

        System.out.println();
        System.out.println("=== 2) Llamando a start(): se crean hilos nuevos ===");
        Contador c3 = new Contador("A");
        Contador c4 = new Contador("B");
        c3.start();
        c4.start();
    }
}

class Contador extends Thread {

    public Contador(String nombre) {
        super(nombre);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            // Thread.currentThread() nos dice QUÉ HILO está ejecutando este código
            System.out.println("Contador " + getName() + ": " + i
                    + "   (lo ejecuta el hilo: " + Thread.currentThread().getName() + ")");
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
