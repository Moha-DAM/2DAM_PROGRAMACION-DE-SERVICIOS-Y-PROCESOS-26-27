package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 7: VARIABLE volatile (diapositiva 28)
 * (Las diapositivas no traen código: este ejemplo es nuevo)
 *
 * - Una variable volatile se guarda siempre en la memoria principal,
 *   no en la caché del procesador.
 * - Así, cuando un hilo la cambia, los demás hilos ven el cambio enseguida.
 *
 * PRUEBA: quita la palabra volatile y ejecuta otra vez.
 * El hilo puede no ver nunca que "parar" cambió a true
 * y el programa se queda colgado (hay que pararlo a mano).
 */
public class VolatileEjemplo {

    public static volatile boolean parar = false;

    // main lanza la excepción (throws) para no llenar el código de try/catch
    public static void main(String[] args) throws InterruptedException {

        Vigilante v = new Vigilante();
        v.start();

        Thread.sleep(1000); // dejamos al hilo dar vueltas 1 segundo

        System.out.println("main: cambio parar a true");
        parar = true;

        v.join();
        System.out.println("main: el hilo ha visto el cambio y ha terminado");
    }
}

class Vigilante extends Thread {

    @Override
    public void run() {
        long vueltas = 0;
        // Bucle vacío a propósito: solo mira la variable una y otra vez
        while (!VolatileEjemplo.parar) {
            vueltas++;
        }
        System.out.println("Vigilante: he visto parar = true después de " + vueltas + " vueltas");
    }
}
