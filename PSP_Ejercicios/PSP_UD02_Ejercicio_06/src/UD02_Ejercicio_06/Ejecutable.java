package UD02_Ejercicio_06;

public class Ejecutable {

	public static void main(String[] args) {
		
	// los 2 clases compartan el mismo Buffer:	
		//  Buffer bf = new Buffer();
		Buffer_WaitNotify bfWN = new Buffer_WaitNotify();
	
		Productor pd = new Productor("Productor Mohammed ", bfWN) ;
		Consumidor cn = new Consumidor("Consumidor Layla ", bfWN) ;
		
		pd.start();
		cn.start();

	}

}
