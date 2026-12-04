package UD02_Ejercicio_06;

import java.lang.Math;

public class Productor extends Thread {
	
	//private Buffer br ;
	Buffer_WaitNotify br ;
		
	/**
	 * @param br
	 * @param pausa
	 */
	public Productor(String nombre, Buffer_WaitNotify br) {
		super(nombre);
		this.br = br;
	}



	public void run() {
		
		for(int i = 0 ; i < 10 ; i++ ) {
			char c  = (char) ('a' + Math.random() * 26);
			br.poner(c);
			System.out.println( getName() + " a pone char : "+ c);
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println( getName() + " ha terminado");
	}

	
}
