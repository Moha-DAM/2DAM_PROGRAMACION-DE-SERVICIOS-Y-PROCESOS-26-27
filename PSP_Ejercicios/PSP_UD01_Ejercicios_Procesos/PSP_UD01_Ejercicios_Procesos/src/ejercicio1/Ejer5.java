package ejercicio1;

import java.io.InputStream;

/**
 * EJER 5
 * Detectar si el Bloc de notas se está ejecutando y, si es así,
 * crear otro proceso que lo cierre (matar el proceso).
 *
 * Pasos:
 *   1. Lanzamos "tasklist" y guardamos TODA su salida en un String.
 *   2. Buscamos "notepad.exe" dentro de ese String.
 *   3. Si está -> lanzamos un segundo proceso: "taskkill /F /IM notepad.exe"
 *
 * Truco: pasamos el texto a minúsculas con toLowerCase(), porque según la
 * versión de Windows aparece "notepad.exe" o "Notepad.exe".
 *
 * Para probarlo: abre el Bloc de notas (o ejecuta el Ejer1) y después el Ejer5.
 */
public class Ejer5 {

	public static void main(String[] args) {

		try {
			// 1. Primer proceso: la lista de procesos en ejecución
			ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", "tasklist");
			Process pLista = pb.start();

			// Guardamos la salida en un String (en vez de imprimirla)
			InputStream is = pLista.getInputStream();
			String salida = "";
			int c;
			while ((c = is.read()) != -1) {
				salida += (char) c;
			}
			is.close();
			pLista.waitFor();

			// 2. ¿Está el Bloc de notas en la lista?
			if (salida.toLowerCase().contains("notepad.exe")) {

				// 3. Segundo proceso: lo matamos con taskkill
				//    /F  = forzar el cierre
				//    /IM = le decimos el nombre del programa
				//    Aquí uso Runtime para que veas la otra forma de lanzar procesos:
				//    exec() hace lo mismo que start(): devuelve un Process.
				Process pMatar = Runtime.getRuntime().exec(new String[] { "cmd.exe", "/c", "taskkill /F /IM notepad.exe" });
				pMatar.waitFor();

				System.out.println("El Bloc de notas estaba abierto. Lo he cerrado.");
			} else {
				System.out.println("El Bloc de notas no está abierto.");
			}

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
	}
}
