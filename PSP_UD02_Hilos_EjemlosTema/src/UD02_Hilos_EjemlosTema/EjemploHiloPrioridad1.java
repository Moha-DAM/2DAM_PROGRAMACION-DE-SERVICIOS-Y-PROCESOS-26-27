package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 5: GESTIÓN DE PRIORIDADES (diapositivas 21 a 23)
 * (Código de la diapositiva CORREGIDO)
 *
 * - Cada hilo HEREDA la prioridad del hilo que lo crea (main tiene 5).
 * - setPriority(int nuevaPrioridad) la cambia, getPriority() la consulta.
 * - Valores: Thread.MIN_PRIORITY = 1, NORM_PRIORITY = 5, MAX_PRIORITY = 10.
 *
 * OJO: en un ordenador con varios núcleos, cada hilo puede tener su propio núcleo
 * y la prioridad casi no se nota. El resultado depende del sistema operativo.
 *
 * Cambios respecto a la diapositiva:
 *   while(!=stopHilo) -> while(!stopHilo)
 *   stopHilo es volatile: sin volatile el bucle puede no parar nunca (punto 7)
 *   c es long: con int, el contador se desborda en 10 segundos
 *   join() antes de leer los contadores, para leerlos cuando ya han parado
 */
class HiloPrioridad1 extends Thread {

    private long c = 0;
    private volatile boolean stopHilo = false;

    public long getContador() {
        return c;
    }

    public void pararHilo() {
        stopHilo = true;
    }

    @Override
    public void run() {
        while (!stopHilo) c++;
    }
}

public class EjemploHiloPrioridad1 {

    // main lanza la excepción (throws) para no llenar el código de try/catch
    public static void main(String[] args) throws InterruptedException {

        HiloPrioridad1 h1 = new HiloPrioridad1();
        HiloPrioridad1 h2 = new HiloPrioridad1();
        HiloPrioridad1 h3 = new HiloPrioridad1();

        System.out.println("Prioridad de main:            " + Thread.currentThread().getPriority());
        System.out.println("Prioridad heredada por h1:    " + h1.getPriority());

        h1.setPriority(Thread.NORM_PRIORITY);
        h2.setPriority(Thread.MAX_PRIORITY);
        h3.setPriority(Thread.MIN_PRIORITY);

        h1.start();
        h2.start();
        h3.start();

        System.out.println("Los hilos cuentan durante 10 segundos...");
        Thread.sleep(10000);

        h1.pararHilo();
        h2.pararHilo();
        h3.pararHilo();

        h1.join();
        h2.join();
        h3.join();

        System.out.println("h2 (prioridad Máxima): " + h2.getContador());
        System.out.println("h1 (prioridad Normal): " + h1.getContador());
        System.out.println("h3 (prioridad Mínima): " + h3.getContador());
    }
}
