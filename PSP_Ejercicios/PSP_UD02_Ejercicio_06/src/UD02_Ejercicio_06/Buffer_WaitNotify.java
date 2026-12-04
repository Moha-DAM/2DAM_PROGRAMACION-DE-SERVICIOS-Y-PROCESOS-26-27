package UD02_Ejercicio_06;

/**
 * Buffer compartido entre Productor y Consumidor.
 * Version MEJORADA con wait() y notify(): no se pierde ningun caracter
 * y el consumidor nunca recoge un espacio.
 */

public class Buffer_WaitNotify {
	
	private char contenido;
	private boolean bufferLleno;

	public Buffer_WaitNotify() {
		this.contenido = ' ';
		this.bufferLleno = false;
	}

	// El productor ESPERA si el buffer esta lleno
	public synchronized void poner(char c) {
		
		while (bufferLleno) {
			try {
				wait(); // espera a que el consumidor recoja el caracter
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		contenido = c;
		bufferLleno = true;
		notify(); // avisa al consumidor: ya hay un caracter
	}

	// El consumidor ESPERA si el buffer esta vacio
	public synchronized char recoger() {
		while (!bufferLleno) {
			try {
				wait(); // espera a que el productor ponga un caracter
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		bufferLleno = false;
		notify(); // avisa al productor: el buffer ya esta vacio
		return contenido;
	}
}
	
