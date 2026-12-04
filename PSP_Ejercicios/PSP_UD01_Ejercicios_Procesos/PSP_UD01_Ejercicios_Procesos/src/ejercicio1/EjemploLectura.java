package ejercicio1;

import java.util.Scanner;

/**
 * EJEMPLO LECTURA  (es el proceso HIJO del Ejer7 y del Ejercicio 2)
 * Programa muy sencillo: pide un texto, lo lee de la entrada estándar
 * (el teclado) y lo escribe en la salida estándar (la pantalla).
 *
 * Pruébalo primero solo, desde el cmd:
 *   1. Abre un cmd y entra en la carpeta "bin" del proyecto:
 *        cd ruta\de\tu\workspace\PSP_UD01_Ejercicios_Procesos\bin
 *   2. Escribe:  java ejercicio1.EjemploLectura
 *   3. Escribe un texto y pulsa Enter.
 */
public class EjemploLectura {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Introduce un texto:");
		String texto = sc.nextLine();          // lee una línea de la entrada estándar

		System.out.println("Texto recibido: " + texto);

		sc.close();
	}
}
