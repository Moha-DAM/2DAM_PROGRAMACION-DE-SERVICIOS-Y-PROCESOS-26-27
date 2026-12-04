package ejercicio1;

import java.io.File;

/**
 * EJER 6
 * Ejecutar un archivo .bat ya preparado y guardar:
 *   - la salida normal en un archivo  -> archivos\salida_ej6.txt
 *   - los errores en otro archivo     -> archivos\errores_ej6.txt
 *
 * El .bat está en la carpeta "archivos" del proyecto: archivos\ej6.bat
 *
 * Pasos:
 *   1. Preparamos el proceso que ejecuta el .bat.
 *   2. ANTES de start(), redirigimos la salida y los errores a archivos
 *      con redirectOutput() y redirectError().
 *   3. Lanzamos el proceso y esperamos a que termine.
 *
 * Nota: en Java "\\" dentro de un String es una sola barra "\".
 */
public class Ejer6 {

	public static void main(String[] args) {

		String bat = "archivos\\ej6.bat";
		String salida = "archivos\\salida_ej6.txt";
		String errores = "archivos\\errores_ej6.txt";

		try {
			// 1. Proceso que ejecuta el .bat
			ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", bat);

			// 2. Redirigimos la salida estándar y la salida de errores a archivos
			pb.redirectOutput(new File(salida));
			pb.redirectError(new File(errores));

			// 3. Lanzamos el proceso y esperamos a que termine
			Process p = pb.start();
			int codigo = p.waitFor();

			System.out.println("El .bat ha terminado con código: " + codigo);
			System.out.println("Salida guardada en:   " + salida);
			System.out.println("Errores guardados en: " + errores);
			System.out.println("(En Eclipse pulsa F5 sobre el proyecto para ver los archivos nuevos)");

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
	}
}
