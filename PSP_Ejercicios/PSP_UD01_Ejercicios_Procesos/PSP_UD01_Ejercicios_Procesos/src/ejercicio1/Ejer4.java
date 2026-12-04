package ejercicio1;

import java.io.InputStream;

/**
 * EJER 4
 * Mostrar los procesos que se están ejecutando en el equipo.
 *
 * Es EL MISMO CÓDIGO que el Ejer2 y el Ejer3. Solo cambia el comando:
 * "tasklist" es el comando de Windows que lista los procesos
 * (en Linux sería "ps -AF").
 *
 * Pasos:
 *   1. Preparamos el proceso: "cmd.exe", "/c", "tasklist"
 *   2. Lo lanzamos con start().
 *   3. Leemos lo que escribe con getInputStream().
 *   4. Esperamos a que termine con waitFor().
 */
public class Ejer4 {

	public static void main(String[] args) {

		ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "tasklist");

		try {
			Process p = pb.start();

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
