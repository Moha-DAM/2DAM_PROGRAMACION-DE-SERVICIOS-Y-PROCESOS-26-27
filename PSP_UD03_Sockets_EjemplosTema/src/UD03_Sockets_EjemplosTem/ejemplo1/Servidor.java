package UD03_Sockets_EjemplosTem.ejemplo1;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * EJEMPLO 1 - SERVIDOR (diapositivas 11 a 18 y 21)
 *
 * El servidor más sencillo posible: atiende a UN cliente.
 *   1. Abre un ServerSocket en un puerto.
 *   2. Espera a que un cliente se conecte (accept).
 *   3. Crea los streams de entrada y salida.
 *   4. Lee el mensaje del cliente.
 *   5. Le contesta.
 *   6. Cierra todo: primero los streams y después los sockets.
 *
 * EJECUTA PRIMERO EL SERVIDOR y después el Cliente.
 */
public class Servidor {

	// Puerto donde escucha el servidor. Evitamos 0-1023 (reservados para http, ftp, email...)
	static final int PUERTO = 5000;

	public static void main(String[] args) {

		try {
			// 1. Abrimos el ServerSocket en el puerto
			ServerSocket miServicio = new ServerSocket(PUERTO);
			System.out.println("SERVIDOR: escuchando en el puerto " + PUERTO + "...");

			// 2. Esperamos a un cliente.
			//    accept() deja el programa BLOQUEADO hasta que un cliente se conecta,
			//    y entonces devuelve un Socket para hablar con ese cliente.
			Socket socketServicio = miServicio.accept();
			System.out.println("SERVIDOR: cliente conectado desde la IP "
					+ socketServicio.getInetAddress().getHostAddress()
					+ " (puerto del cliente: " + socketServicio.getPort() + ")");

			// 3. Creamos los streams sobre el socket del cliente
			//    entrada -> para LEER lo que nos envía el cliente
			//    salida  -> para ESCRIBIR al cliente
			DataInputStream entrada = new DataInputStream(socketServicio.getInputStream());
			DataOutputStream salida = new DataOutputStream(socketServicio.getOutputStream());

			// 4. Leemos el mensaje del cliente.
			//    readUTF() también espera (bloquea) hasta que llega el mensaje.
			String mensaje = entrada.readUTF();
			System.out.println("SERVIDOR: el cliente dice: " + mensaje);

			// 5. Le respondemos. Lo que escribimos con writeUTF el cliente lo lee con readUTF
			salida.writeUTF("Hola cliente, he recibido tu mensaje: " + mensaje);

			// 6. Cerramos: PRIMERO los streams y DESPUÉS los sockets (diapositiva 18)
			salida.close();
			entrada.close();
			socketServicio.close();
			miServicio.close();
			System.out.println("SERVIDOR: conexión cerrada. Fin del servidor.");

		} catch (IOException e) {
			System.out.println("SERVIDOR: error: " + e);
		}
	}
}
