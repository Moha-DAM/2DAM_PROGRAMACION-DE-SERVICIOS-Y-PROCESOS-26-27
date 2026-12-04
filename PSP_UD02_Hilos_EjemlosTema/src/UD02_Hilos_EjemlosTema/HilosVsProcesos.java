package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 1: HILOS VS. PROCESOS (diapositivas 2 a 5)
 * (Las diapositivas no traen código: este ejemplo es nuevo)
 *
 * - Al ejecutar un programa Java se crea un PROCESO.
 *   Dentro de él hay, como mínimo, un hilo: el hilo "main".
 * - Los hilos del mismo proceso COMPARTEN los datos (aquí, la variable "contador").
 * - Cada hilo tiene su propia pila: las variables locales (como "i") son solo suyas.
 * - El proceso sigue vivo mientras quede al menos un hilo activo:
 *   main termina primero, pero el programa no acaba hasta que terminan los otros hilos.
 */
public class HilosVsProcesos {

    // Dato COMPARTIDO por todos los hilos del proceso
    private static int contador = 0;

    // Suma 1 al contador compartido (synchronized se explica en el punto 6)
    public static synchronized int sumar() {
        contador++;
        return contador;
    }

    public static void main(String[] args) {

        System.out.println("El programa empieza en el hilo: " + Thread.currentThread().getName());

        Trabajador t1 = new Trabajador("Hilo-1");
        Trabajador t2 = new Trabajador("Hilo-2");
        t1.start();
        t2.start();

        System.out.println("El hilo main termina aquí... pero el proceso sigue vivo");
    }
}

class Trabajador extends Thread {

    public Trabajador(String nombre) {
        super(nombre);
    }

    @Override
    public void run() {
        // "i" es una variable local: cada hilo tiene la suya en su propia pila
        for (int i = 1; i <= 3; i++) {
            int valor = HilosVsProcesos.sumar();
            System.out.println(getName() + " -> su vuelta " + i + " | contador compartido = " + valor);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(getName() + " termina");
    }
}
