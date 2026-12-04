package UD02_Ejemplo_HiloSynchronized;

/**
 * Cuenta bancaria compartida por varias personas (hilos).
 */
public class Cuenta {

    private int saldo;

    public Cuenta(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    public int getSaldo() {
        return saldo;
    }

    // OPCION A: quita la palabra synchronized  -> el saldo puede quedar en negativo
    // OPCION B: deja la palabra synchronized   -> funciona bien
    public  void retirarDinero(int cantidad, String nombre) {

        System.out.println(nombre + " consulta el saldo: " + saldo + " euros");

        if (saldo >= cantidad) {
            System.out.println(nombre + " ve que hay dinero y se prepara para retirar " + cantidad + " euros");

            // Simulamos el tiempo que tarda la persona en el cajero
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