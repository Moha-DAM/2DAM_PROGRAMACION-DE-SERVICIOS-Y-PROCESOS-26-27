package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 4: SUSPENSIÓN DE UN HILO CON sleep() (diapositiva 15)
 * (Las diapositivas no traen código: este ejemplo es nuevo)
 *
 * - static void sleep(long millis): duerme el hilo ACTUAL durante X milisegundos.
 * - Mientras duerme, el hilo está bloqueado y la CPU puede atender a otros hilos.
 * - sleep() puede lanzar InterruptedException, por eso va dentro de try/catch.
 * - suspend() y resume() también suspendían hilos, pero están OBSOLETOS: no usarlos.
 */
public class SleepEjemplo {

    public static void main(String[] args) {
        CuentaAtras h = new CuentaAtras();
        h.start();
    }
}

class CuentaAtras extends Thread {

    @Override
    public void run() {
        for (int i = 5; i >= 1; i--) {
            System.out.println(i + "...");
            try {
                Thread.sleep(1000); // 1000 milisegundos = 1 segundo
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("¡Despegue!");
    }
}
