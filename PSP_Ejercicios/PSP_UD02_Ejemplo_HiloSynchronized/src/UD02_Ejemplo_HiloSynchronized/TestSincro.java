package UD02_Ejemplo_HiloSynchronized;

public class TestSincro {

	public static void main(String[] args) {
		  // 1. Creamos la cuenta compartida con 40 euros
        Cuenta cuenta = new Cuenta(40);
 
        // 2. Creamos las dos personas (hilos) con la MISMA cuenta
        Persona p1 = new Persona("Ana", cuenta, 40);
        Persona p2 = new Persona("Luis", cuenta, 30);
 
        // 3. Arrancamos los hilos
        p1.start();
        p2.start();
 
        // 4. El main espera a que terminen las dos personas
        try {
            p1.join();
            p2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
 
        // 5. Mostramos el saldo final
        System.out.println("-----------------------------");
        System.out.println("Saldo final: " + cuenta.getSaldo() + " euros");

	}

}
