package ej14_synchronized_metodo;

/**
 * PUNTO 6: SINCRONIZAR UN MÉTODO (diapositivas 24, 25 y 27)
 * (Las diapositivas solo traen el enunciado: este ejemplo lo completa)
 *
 * - Los hilos se comunican compartiendo un objeto (Cuenta),
 *   que reciben en su constructor (constructor de Persona).
 * - Sin sincronizar, el resultado depende del orden de ejecución.
 * - Un método synchronized toma el bloqueo del objeto:
 *   si está libre, lo toma y se ejecuta; si está ocupado, espera.
 *
 * Ejemplo: la cuenta tiene 40 euros. Ana quiere sacar 40 y Luis 30.
 *   OPCIÓN A: quita "synchronized" -> los dos sacan dinero y el saldo queda en -30
 *   OPCIÓN B: deja  "synchronized" -> solo saca el primero, el saldo nunca es negativo
 */
public class TestSincro {

    public static void main(String[] args) {

        Cuenta cuenta = new Cuenta(40); // objeto compartido

        Persona p1 = new Persona("Ana", cuenta, 40);
        Persona p2 = new Persona("Luis", cuenta, 30);

        p1.start();
        p2.start();

        try {
            p1.join();
            p2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("-----------------------------");
        System.out.println("Saldo final: " + cuenta.getSaldo() + " euros");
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

    // OPCIÓN A: void retirarDinero(...)      OPCIÓN B: synchronized void retirarDinero(...)
    public synchronized void retirarDinero(int cantidad, String nombre) {

        System.out.println(nombre + " consulta el saldo: " + saldo + " euros");

        if (saldo >= cantidad) {
            System.out.println(nombre + " ve que hay dinero y se prepara para retirar " + cantidad + " euros");
            try {
                Thread.sleep(500); // tiempo en el cajero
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

    private Cuenta cuenta; // objeto compartido, recibido en el constructor
    private int cantidad;

    public Persona(String nombre, Cuenta cuenta, int cantidad) {
        super(nombre);
        this.cuenta = cuenta;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        cuenta.retirarDinero(cantidad, getName());
    }
}
