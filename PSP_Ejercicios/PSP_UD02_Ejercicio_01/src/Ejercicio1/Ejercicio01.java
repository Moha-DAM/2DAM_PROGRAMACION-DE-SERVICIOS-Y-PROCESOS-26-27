package Ejercicio1;

public class Ejercicio01 extends Thread {

	
		
	/**
	 * @param name
	 */
	public Ejercicio01(String name) {
		super(name);
	}


	public void run() {
		
		for(int i = 0 ; i<= 1000 ; i++) {
			System.out.println(getName()+ " : " + i);
			
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}		
		System.out.println("El hilo "+getName()+" ha terminado de Contar");
	}	
	
	public static void main(String[] args) {
		
		Ejercicio01 hilo1 = new Ejercicio01("Hilo 01");
		Ejercicio01 hilo2 = new Ejercicio01("Hilo 02");

		
		hilo1.start(); 
		hilo2.start();
	}

}
