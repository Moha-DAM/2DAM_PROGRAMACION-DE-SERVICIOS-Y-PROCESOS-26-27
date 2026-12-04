package UD03_Sockets_EjemplosTem.ejemplo4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

/**
 * EJEMPLO 4 - CLIENTE (ejecútalo 2 o 3 veces a la vez)
 *
 *   1. Se conecta al servidor multicliente.
 *   2. Crea los streams.
 *   3. Lee el saludo del servidor.
 *   4. Bucle: el usuario escribe un mensaje, se envía, y se muestra la respuesta.
 *      Cuando el usuario escribe "fin", el bucle termina.
 *   5. Cierra todo.
 */
public class Cliente {

	static final String HOST = "localhost";
	static final int PUERTO = 5003;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			// 1. Nos conectamos
			Socket miCliente = new Socket(HOST, PUERTO);

			// 2. Streams
			DataInputStream entrada = new DataInputStream(miCliente.getInputStream());
			DataOutputStream salida = new DataOutputStream(miCliente.getOutputStream());

			// 3. Saludo del servidor
			System.out.println(entrada.readUTF());

			// 4. Conversación
			String mensaje = "";
			while (!mensaje.equalsIgnoreCase("fin")) {
				System.out.print("Tú: ");
				mensaje = sc.nextLine();
				salida.writeUTF(mensaje);                 // enviamos
				System.out.println(entrada.readUTF());    // respuesta (o despedida si era "fin")
			}

			// 5. Cerramos
			salida.close();
			entrada.close();
			miCliente.close();

		} catch (IOException e) {
			System.out.println("CLIENTE: error: " + e);
		}

		sc.close();
	}
}
