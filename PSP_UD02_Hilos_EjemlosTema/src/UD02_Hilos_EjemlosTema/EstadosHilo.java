package UD02_Hilos_EjemlosTema;

/**
 * PUNTO 3: ESTADOS DE UN HILO (diapositiva 13)
 * (Las diapositivas no traen código: este ejemplo es nuevo)
 *
 * El método getState() nos dice el estado del hilo. Equivalencias:
 *
 *   Diapositiva               getState() en Java
 *   -----------------------   ----------------------------------------
 *   New       (Nuevo)         NEW
 *   Runnable  (Ejecutable)    RUNNABLE
 *   Blocked   (Bloqueado)     TIMED_WAITING (sleep), WAITING (wait, join)
 *                             o BLOCKED (esperando un synchronized)
 *   Dead      (Muerto)        TERMINATED
 */
public class EstadosHilo {

    // main lanza la excepción (throws) para no llenar el código de try/catch
    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== New -> Runnable -> Bloqueado (sleep) -> Dead ===");
        Dormilon h = new Dormilon();
        System.out.println("1. Después de new:         " + h.getState());

        h.start();
        Thread.sleep(500); // damos tiempo a que el hilo se ponga a dormir
        System.out.println("3. Mientras hace sleep():  " + h.getState());

        h.join(); // esperamos a que termine
        System.out.println("4. Cuando run() termina:   " + h.getState());

        System.out.println();
        System.out.println("=== Bloqueado: el objeto ya está bloqueado por otro hilo ===");
        Usuario a = new Usuario("A");
        Usuario b = new Usuario("B");
        a.start();
        Thread.sleep(200); // A entra primero en el método synchronized
        b.start();
        Thread.sleep(200);
        System.out.println("B quiere entrar, pero A tiene el bloqueo. Estado de B: " + b.getState());
        a.join();
        b.join();
    }
}

class Dormilon extends Thread {

    @Override
    public void run() {
        System.out.println("2. Dentro de run():        " + getState());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class Recurso {

    // synchronized: solo un hilo puede estar dentro a la vez (punto 6)
    public static synchronized void usar(String quien) {
        System.out.println(quien + " entra en el método synchronized (tarda 1 segundo)");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(quien + " sale y libera el bloqueo");
    }
}

class Usuario extends Thread {

    public Usuario(String nombre) {
        super(nombre);
    }

    @Override
    public void run() {
        Recurso.usar(getName());
    }
}
