package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 4: SINCRONIZACIÓN BÁSICA CON join() (diapositivas 18 y 19)
 * (Código de la diapositiva CORREGIDO)
 *
 * - join() hace que el hilo que llama (aquí, main) ESPERE
 *   a que termine el hilo sobre el que se llama.
 * - Por eso "FINAL DEL PROGRAMA" siempre sale lo último.
 *
 * Errores corregidos de la diapositiva:
 *   super(n) -> super(nom)      intn -> int n      getname() -> getName()
 *   system.out -> System.out    i<n -> i<=n (para que salga como en la diapositiva 19)
 */
class HiloJoin extends Thread {

    private int n;

    public HiloJoin(String nom, int n) {
        super(nom);
        this.n = n;
    }

    @Override
    public void run() {
        for (int i = 1; i <= n; i++) {
            System.out.println(getName() + ": " + i);
            try {
                sleep(1000);
            } catch (InterruptedException ignore) {
            }
        }
        System.out.println("Fin bucle " + getName());
    }
}

public class EjemploJoin {

    public static void main(String[] args) {
        HiloJoin h1 = new HiloJoin("Hilo1", 3);
        HiloJoin h2 = new HiloJoin("Hilo2", 5);
        HiloJoin h3 = new HiloJoin("Hilo3", 7);

        h1.start();
        h2.start();
        h3.start();

        try {
            h1.join(); // main espera a que termine h1
            h2.join(); // main espera a que termine h2
            h3.join(); // main espera a que termine h3
        } catch (InterruptedException e) {
        }

        System.out.println("FINAL DEL PROGRAMA");
    }
}
