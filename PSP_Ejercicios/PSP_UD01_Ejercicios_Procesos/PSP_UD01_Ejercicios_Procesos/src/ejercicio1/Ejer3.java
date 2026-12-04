package ejercicio1;

import java.io.InputStream;

/**
 * EJER 3
 * Obtener la dirección MAC del equipo y mostrarla por pantalla.
 *
 * Es EL MISMO CÓDIGO que el Ejer2. Solo cambia el comando:
 * "getmac" es el comando de Windows que muestra la dirección MAC.
 *
 * Pasos:
 *   1. Preparamos el proceso: "cmd.exe", "/c", "getmac"
 *   2. Lo lanzamos con start().
 *   3. Leemos lo que escribe con getInputStream().
 *   4. Esperamos a que termine con waitFor().
 */
public class Ejer3 {

	public static void main(String[] args) {

		ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "getmac");

		try {
			Process p = pb.start();

			System.out.println("Direcciones MAC del equipo:");
			InputStream is = p.getInputStream();
			int c;
			while ((c = is.read()) != -1) {
				System.out.print((char) c);
			}
			is.close();

			int codigo = p.waitFor();
			System.out.println("\nEl comando ha terminado con código: " + codigo);

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
	}
}
