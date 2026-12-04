package ejercicio1;

/**
 * EJER 1
 * Ejecutar una aplicación de Windows (el Bloc de notas)
 * y mostrar por pantalla el ID (PID) que el sistema le asigna.
 *
 * Pasos:
 *   1. Preparamos el proceso con ProcessBuilder.
 *   2. Lo lanzamos con start()  -> nos devuelve un objeto Process.
 *   3. Con el Process pedimos su PID con pid().
 *
 * Ojo: lanzamos "notepad.exe" directamente (sin cmd.exe), porque si lo
 * lanzáramos con el cmd, el PID que veríamos sería el del cmd.
 */
public class Ejer1 {

	public static void main(String[] args) {

		// 1. Preparamos el proceso: el programa que queremos abrir
		ProcessBuilder pb = new ProcessBuilder("notepad.exe");

		try {
			// 2. Lanzamos el proceso (se abre el Bloc de notas)
			Process p = pb.start();

			// 3. Mostramos el PID que le ha dado el sistema operativo
			System.out.println("Bloc de notas abierto.");
			System.out.println("PID del Bloc de notas: " + p.pid());

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}
	}
}
