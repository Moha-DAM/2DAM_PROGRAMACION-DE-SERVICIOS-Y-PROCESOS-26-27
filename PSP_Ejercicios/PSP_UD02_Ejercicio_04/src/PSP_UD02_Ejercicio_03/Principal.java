package PSP_UD02_Ejercicio_03;

public class Principal {

	public static void main(String[] args) {
		
		Thread hilo1 = new Thread( new DetonadorConRetardo("Hilo 1", 3)); 
		Thread hilo2 = new Thread( new DetonadorConRetardo("Hilo 2", 6)); 
		Thread hilo3 = new Thread( new DetonadorConRetardo("Hilo 3", 8)); 
		Thread hilo4 = new Thread( new DetonadorConRetardo("Hilo 4", 10)); 
		
		hilo1.start();
		hilo2.start();
		hilo3.start();
		hilo4.start();
		
		
		try {
			hilo1.join(); //con join() main Espera a que el hilo termine
			hilo2.join();
			hilo3.join();
			hilo4.join();
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println(" Todos los hilos Estan terminados");
	}

}
