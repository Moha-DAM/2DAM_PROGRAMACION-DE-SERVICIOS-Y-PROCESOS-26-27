package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 8: SINCRONIZACIÓN CON wait() Y notify() (diapositivas 31 a 33)
 * (La diapositiva 33 tiene "..." vacíos: este ejemplo lo completa.
 *  Es el mismo esquema productor-consumidor del PDF adicional)
 *
 * - wait():      el hilo LIBERA el bloqueo y espera hasta que otro lo despierte.
 * - notify():    despierta a UN hilo que esté esperando en el mismo objeto.
 * - notifyAll(): despierta a TODOS (más seguro si hay varios hilos esperando).
 * - Los tres solo se pueden usar dentro de synchronized.
 * - Se usa while (y no if) para volver a comprobar la condición al despertar.
 *
 * El generador es más rápido que el consumidor, así que tendrá que esperar.
 */
public class WaitNotify {

    public static void main(String[] args) {

        Almacen almacen = new Almacen(); // objeto compartido

        Generador g = new Generador(almacen);
        Consumidor c = new Consumidor(almacen);

        g.start();
        c.start();
    }
}

class Almacen {

    private int valor;
    private boolean disponible = false; // ¿hay un valor esperando a ser consumido?

    public synchronized void generator(int v) throws InterruptedException {
        while (disponible) {
            System.out.println("   (Generador espera: el almacén está lleno)");
            wait(); // espera hasta que el consum consuma
        }
        valor = v;
        disponible = true;
        System.out.println("Generador pone: " + v);
        notify(); // notifica al consum
    }

    public synchronized int consum() throws InterruptedException {
        while (!disponible) {
            System.out.println("   (Consumidor espera: el almacén está vacío)");
            wait(); // espera hasta que haya un valor disponible
        }
        disponible = false;
        System.out.println("Consumidor coge: " + valor);
        notify(); // notifica al generator
        return valor;
    }
}

class Generador extends Thread {

    private Almacen almacen;

    public Generador(Almacen almacen) {
        this.almacen = almacen;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                almacen.generator(i);
                Thread.sleep(300); // rápido
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Generador ha terminado");
    }
}

class Consumidor extends Thread {

    private Almacen almacen;

    public Consumidor(Almacen almacen) {
        this.almacen = almacen;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) { // mismo número de vueltas que el generador
                almacen.consum();
                Thread.sleep(1000); // lento
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Consumidor ha terminado");
    }
}
