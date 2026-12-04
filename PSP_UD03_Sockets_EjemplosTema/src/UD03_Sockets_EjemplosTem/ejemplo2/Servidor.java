package UD03_Sockets_EjemplosTem.ejemplo2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * EJEMPLO 2 - SERVIDOR CON OBJETOS (diapositivas 22 a 24)
 *
 *   1. Abre el ServerSocket y espera a un cliente (accept).
 *   2. Crea los streams de OBJETOS: primero la salida y después la entrada.
 *   3. Recibe un objeto Persona con readObject().
 *   4. Lo modifica (nombre en mayúsculas y edad + 1).
 *   5. Se lo devuelve al cliente con writeObject().
 *   6. Cierra todo.
 *
 * EJECUTA PRIMERO EL SERVIDOR y después el Cliente.
 */
public class Servidor {

	static final int PUERTO = 5001;

	public static void main(String[] args) {

		try {
			// 1. Abrimos el puerto y esperamos a un cliente
			ServerSocket miServicio = new ServerSocket(PUERTO);
			System.out.println("SERVIDOR: escuchando en el puerto " + PUERTO + "...");
			Socket socketServicio = miServicio.accept();
			System.out.println("SERVIDOR: cliente conectado.");

			// 2. Streams de objetos.
			//    MUY IMPORTANTE: primero creamos la SALIDA y hacemos flush(), y después la ENTRADA.
			//    El constructor de ObjectInputStream se queda esperando la "cabecera" que envía
			//    el ObjectOutputStream del otro lado. Si los dos crean primero la entrada,
			//    los dos se quedan esperando para siempre.
			ObjectOutputStream salida = new ObjectOutputStream(socketServicio.getOutputStream());
			salida.flush();
			ObjectInputStream entrada = new ObjectInputStream(socketServicio.getInputStream());

			// 3. Recibimos el objeto.
			//    readObject() devuelve un Object: hay que hacer cast a Persona.
			Persona p = (Persona) entrada.readObject();
			System.out.println("SERVIDOR: objeto recibido: " + p);

			// 4. Lo modificamos
			p.setNombre(p.getNombre().toUpperCase());
			p.setEdad(p.getEdad() + 1);
			System.out.println("SERVIDOR: lo modifico y lo devuelvo: " + p);

			// 5. Se lo devolvemos al cliente. flush() = envíalo ya
			salida.writeObject(p);
			salida.flush();

			// 6. Cerramos: primero streams y después sockets
			salida.close();
			entrada.close();
			socketServicio.close();
			miServicio.close();
			System.out.println("SERVIDOR: fin.");

		} catch (IOException e) {
			System.out.println("SERVIDOR: error: " + e);
		} catch (ClassNotFoundException e) {
			// readObject() obliga a capturarla: salta si no existe la clase del objeto recibido
			System.out.println("SERVIDOR: no conozco la clase del objeto recibido: " + e);
		}
	}
}
