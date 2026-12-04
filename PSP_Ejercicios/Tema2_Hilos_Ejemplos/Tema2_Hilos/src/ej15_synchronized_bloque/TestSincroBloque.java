package ej15_synchronized_bloque;

/**
 * PUNTO 6: SINCRONIZAR UN GRUPO DE INSTRUCCIONES (diapositiva 26)
 * (La diapositiva solo trae el bloque: este ejemplo lo completa)
 *
 *     synchronized (c) {
 *         c.retirarDinero(10, "nombre");
 *     }
 *
 * - Entre paréntesis va la referencia al objeto que queremos bloquear.
 * - Si está bloqueado, el hilo espera. Si está libre, lo bloquea y ejecuta el bloque.
 * - Es mejor evitarlo y sincronizar el método completo (punto anterior):
 *   va más con la programación orientada a objetos.
 * - La sincronización baja el rendimiento: úsala solo donde sea necesario.
 *
 * Aquí el método retirarDinero NO es synchronized:
 * la sincronización la hace la Persona con el bloque.
 */
public class TestSincroBloque {

    public static void main(String[] args) {

        Cuenta c = new Cuenta(40);

        Persona p1 = new Persona("Ana", c, 40);
        Persona p2 = new Persona("Luis", c, 30);

        p1.start();
        p2.start();

        try {
            p1.join();
            p2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("-----------------------------");
        System.out.println("Saldo final: " + c.getSaldo() + " euros");
    }
}

class Cuenta {

    private int saldo;

    public Cuenta(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    public int getSaldo() {
        return saldo;
    }

    // SIN synchronized
    public void retirarDinero(int cantidad, String nombre) {

        System.out.println(nombre + " consulta el saldo: " + saldo + " euros");

        if (saldo >= cantidad) {
            System.out.println(nombre + " ve que hay dinero y se prepara para retirar " + cantidad + " euros");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            saldo = saldo - cantidad;
            System.out.println(nombre + " retira " + cantidad + " euros. Saldo actual: " + saldo + " euros");
        } else {
            System.out.println(nombre + " NO puede retirar " + cantidad + " euros. Saldo insuficiente");
        }
    }
}

class Persona extends Thread {

    private Cuenta c;
    private int cantidad;

    public Persona(String nombre, Cuenta c, int cantidad) {
        super(nombre);
        this.c = c;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        // Bloque sincronizado: bloquea el objeto c mientras se ejecuta
        synchronized (c) {
            c.retirarDinero(cantidad, getName());
        }
    }
}
