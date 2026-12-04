package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 4: TERMINAR UN HILO CON UN BOOLEAN (diapositivas 15 y 16)
 * (La diapositiva tiene la clase, pero "// Alguna tarea a realizar" está vacío
 *  y no hay main: este ejemplo lo completa)
 *
 * - stop(), destroy() y suspend() están OBSOLETOS.
 * - Lo ideal: controlar nosotros el bucle con un boolean,
 *   para que run() termine de forma natural.
 * - Llamamos a setTerminar(true) cuando queremos que el hilo termine.
 */
public class TerminarConBoolean {

    // main lanza la excepción (throws) para no llenar el código de try/catch
    public static void main(String[] args) throws InterruptedException {

        MiRunnable tarea = new MiRunnable();
        Thread hilo = new Thread(tarea);
        hilo.start();

        Thread.sleep(3500); // dejamos trabajar al hilo 3,5 segundos

        System.out.println("main: pido al hilo que termine");
        tarea.setTerminar(true);

        hilo.join(); // esperamos a que termine de verdad
        System.out.println("main: el hilo ha terminado. isAlive = " + hilo.isAlive());
    }
}

class MiRunnable implements Runnable {

    // volatile: el cambio que hace main se ve enseguida en este hilo (punto 7)
    private volatile boolean terminar = false;

    public void setTerminar(boolean terminar) {
        this.terminar = terminar;
    }

    @Override
    public void run() {
        int vuelta = 1;
        while (!terminar) {
            // Alguna tarea a realizar
            System.out.println("Hilo trabajando... vuelta " + vuelta);
            vuelta++;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Hilo: salgo del bucle y run() termina");
    }
}
