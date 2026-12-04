package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 7: PAUSAR Y REANUDAR UN HILO (pause-resume) (diapositivas 29 y 30)
 * (En la diapositiva faltan increment(), display(), el método para reanudar
 *  y el main: este ejemplo los completa)
 *
 * suspend() y resume() están obsoletos. En su lugar usamos una variable:
 *   pause = 1 -> el reloj funciona
 *   pause = 2 -> el reloj está en pausa
 *   pause = 3 -> el reloj se para definitivamente (sale del bucle y run() termina)
 *
 * El nombre de los métodos no importa (setPause, pausar, reanudar...):
 * lo importante es que sean synchronized.
 */
public class ThreadClock implements Runnable {

    // volatile: el cambio que hace main se ve enseguida en el hilo
    private volatile int pause = 1;
    private int segundos = 0;

    @Override
    public void run() {
        try {
            while ((pause == 1) || (pause == 2)) {
                if (pause == 1) {
                    // Acciones que hace el hilo
                    this.increment();
                    this.display();
                }
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Reloj parado definitivamente");
    }

    private void increment() {
        segundos++;
    }

    private void display() {
        System.out.println("Reloj: " + segundos + " s");
    }

    // Cambia el valor de pause: 1 = funcionar, 2 = pausa
    public synchronized void setPause(int pause) {
        this.pause = pause;
    }

    public synchronized void pausar() {
        this.pause = 2;
    }

    public synchronized void reanudar() { // hace el papel del antiguo resume()
        this.pause = 1;
    }

    public synchronized void stop() {
        this.pause = 3;
    }

    // main lanza la excepción (throws) para no llenar el código de try/catch
    public static void main(String[] args) throws InterruptedException {

        ThreadClock reloj = new ThreadClock();
        Thread hilo = new Thread(reloj);
        hilo.start();

        Thread.sleep(3500);
        System.out.println("--- PAUSA ---");
        reloj.pausar(); // lo mismo que reloj.setPause(2)

        Thread.sleep(3000);
        System.out.println("--- REANUDAR ---");
        reloj.reanudar(); // lo mismo que reloj.setPause(1)

        Thread.sleep(3000);
        System.out.println("--- STOP ---");
        reloj.stop();
    }
}
