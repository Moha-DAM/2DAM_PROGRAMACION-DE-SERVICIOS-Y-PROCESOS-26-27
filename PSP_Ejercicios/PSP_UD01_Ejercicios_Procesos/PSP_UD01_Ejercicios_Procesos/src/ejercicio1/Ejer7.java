package ejercicio1;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Scanner;

/**
 * EJER 7
 * Este programa (el PADRE) pide un texto al usuario, se lo envía al programa
 * EjemploLectura (el HIJO), recoge lo que escribe el hijo y lo muestra.
 *
 * Pasos:
 *   1. Pedimos un texto al usuario.
 *   2. Lanzamos EjemploLectura como un proceso nuevo:
 *        java ejercicio1.EjemploLectura
 *      desde la carpeta "bin", que es donde Eclipse guarda los .class
 *   3. ESCRIBIMOS el texto en la entrada del hijo  -> getOutputStream()
 *   4. LEEMOS lo que escribe el hijo               -> getInputStream()
 *   5. Esperamos a que el hijo termine              -> waitFor()
 */
public class Ejer7 {

	public static void main(String[] args) {

		// 1. Pedimos el texto al usuario
		Scanner sc = new Scanner(System.in);
		System.out.print("Escribe un texto para enviar a EjemploLectura: ");
		String texto = sc.nextLine();

		try {
			// 2. Preparamos el proceso hijo.
			//    En clase se escribe simplemente "java". Aquí uso la ruta completa
			//    del java que está usando Eclipse, así funciona aunque "java"
			//    no esté en el PATH de tu Windows.
			String java = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";

			ProcessBuilder pb = new ProcessBuilder(java, "ejercicio1.EjemploLectura");
			pb.directory(new File("bin"));     // carpeta donde están los .class
			Process p = pb.start();

			// 3. Enviamos el texto al hijo (como si lo escribiera con el teclado)
			//    "\n" = pulsar Enter.  close() = "ya no hay más datos".
			OutputStream os = p.getOutputStream();
			os.write((texto + "\n").getBytes());
			os.flush();
			os.close();

			// 4. Leemos lo que escribe el hijo y lo mostramos
			System.out.println("--- Lo que ha escrito EjemploLectura ---");
			InputStream is = p.getInputStream();
			int c;
			while ((c = is.read()) != -1) {
				System.out.print((char) c);
			}
			is.close();

			// 5. Esperamos a que termine
			int codigo = p.waitFor();
			System.out.println("--- EjemploLectura ha terminado con código: " + codigo + " ---");

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}

		sc.close();
	}
}
