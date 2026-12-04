package ejercicios_1;

public class Ej3Thread extends Thread{

	
	
/**
	 * @param nombre
	 */
	public Ej3Thread(String nombre) {
		super(nombre);
		
	}

	public void run() {

		for(int op = 1 ; op<=3 ; op++) {
			System.out.println(getName() + " Operacion : "+op);
			
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println(getName()  + " Ha Terminado sus 3 Operaciones ");
		
	}
	
	
	//Main ----------------------------------------------------------------------	
	public static void main(String[] args) {
		Ej3Thread persona1 = new Ej3Thread("Persona1");
		Ej3Thread persona2 = new Ej3Thread("Persona2");
		
		persona1.start();
		persona2.start();
	}

}
