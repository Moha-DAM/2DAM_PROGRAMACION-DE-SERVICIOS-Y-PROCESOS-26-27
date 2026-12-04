package UD03_Sockets_EjemplosTem.ejemplo2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

/**
 * EJEMPLO 2 - CLIENTE CON OBJETOS (diapositivas 22 a 24)
 *
 *   1. Pide al usuario un nombre y una edad y crea un objeto Persona.
 *   2. Se conecta al servidor.
 *   3. Crea los streams de OBJETOS: primero la salida y después la entrada.
 *   4. Envía la Persona con writeObject().
 *   5. Recibe la Persona modificada con readObject().
 *   6. Cierra todo.
 */
public class Cliente {

	static final String HOST = "localhost";
	static final int PUERTO = 5001;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// 1. Creamos el objeto que vamos a enviar
		System.out.print("CLIENTE: nombre: ");
		String nombre = sc.nextLine();
		System.out.print("CLIENTE: edad: ");
		int edad = Integer.parseInt(sc.nextLine());
		Persona p = new Persona(nombre, edad);

		try {
			// 2. Nos conectamos al servidor
			Socket miCliente = new Socket(HOST, PUERTO);
			System.out.println("CLIENTE: conectado al servidor " + HOST + ":" + PUERTO);

			// 3. Streams de objetos: PRIMERO la salida (+ flush) y DESPUÉS la entrada
			ObjectOutputStream salida = new ObjectOutputStream(miCliente.getOutputStream());
			salida.flush();
			ObjectInputStream entrada = new ObjectInputStream(miCliente.getInputStream());

			// 4. Enviamos el objeto
			salida.writeObject(p);
			salida.flush();
			System.out.println("CLIENTE: he enviado: " + p);

			// 5. Recibimos el objeto modificado (cast a Persona)
			Persona modificada = (Persona) entrada.readObject();
			System.out.println("CLIENTE: el servidor me devuelve: " + modificada);

			// 6. Cerramos
			salida.close();
			entrada.close();
			miCliente.close();

		} catch (IOException e) {
			System.out.println("CLIENTE: error: " + e);
		} catch (ClassNotFoundException e) {
			System.out.println("CLIENTE: no conozco la clase del objeto recibido: " + e);
		}

		sc.close();
	}
}
