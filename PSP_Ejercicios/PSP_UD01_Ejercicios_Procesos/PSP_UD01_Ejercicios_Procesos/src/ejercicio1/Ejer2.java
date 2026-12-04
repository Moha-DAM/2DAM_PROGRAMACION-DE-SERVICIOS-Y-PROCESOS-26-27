package ejercicio1;

import java.io.InputStream;

/**
 * EJER 2
 * Ejecutar un comando de Windows (dir) y mostrar su resultado por pantalla.
 *
 * Pasos:
 *   1. Preparamos el proceso: "cmd.exe", "/c", "dir"
 *      ("/c" = ejecuta el comando y después cierra la consola)
 *   2. Lo lanzamos con start().
 *   3. Leemos lo que escribe el proceso hijo con getInputStream().
 *   4. Esperamos a que termine con waitFor() y mostramos su código de salida.
 */
public class Ejer2 {

	public static void main(String[] args) {

		// 1. Preparamos el proceso
		ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "dir");

		try {
			// 2. Lo lanzamos
			Process p = pb.start();

			// 3. Leemos la salida del hijo carácter a carácter
			//    read() devuelve -1 cuando ya no hay nada más que leer
			InputStream is = p.getInputStream();
			int c;
			while ((c = is.read()) != -1) {
				System.out.print((char) c);
			}
			is.close();

			// 4. Esperamos a que termine (0 = todo ha ido bien)
			int codigo = p.waitFor();
			System.out.println("\nEl comando ha terminado con código: " + codigo);

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
	}
}
