package UD02_Ejemplo_HiloSynchronized;

/**
 * Cada persona es un hilo que quiere sacar dinero de la cuenta compartida.
 */
public class Persona extends Thread {

    private Cuenta cuenta;   // objeto compartido (lo recibe en el constructor)
    private int cantidad;    // dinero que quiere sacar

    public Persona(String nombre, Cuenta cuenta, int cantidad) {
        super(nombre);       // nombre del hilo
        this.cuenta = cuenta;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        cuenta.retirarDinero(cantidad, getName());
    }
}
