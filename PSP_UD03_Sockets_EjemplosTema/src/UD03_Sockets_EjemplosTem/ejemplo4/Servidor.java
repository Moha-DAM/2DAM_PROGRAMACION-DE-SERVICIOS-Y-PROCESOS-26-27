package UD03_Sockets_EjemplosTem.ejemplo4;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * EJEMPLO 4 - SERVIDOR QUE ATIENDE A VARIOS CLIENTES A LA VEZ (diapositivas 31 a 33)
 *
 * Los servidores de los ejemplos 1, 2 y 3 solo atienden a UN cliente.
 * La solución para atender a muchos a la vez es el MULTIHILO (UD2):
 * cada cliente es atendido por su propio hilo (ServidorHilo).
 *
 *   1. Crea el ServerSocket.
 *   2. Bucle: espera a un cliente con accept().
 *   3. Cuando llega un cliente, crea un ServidorHilo pasándole su Socket.
 *   4. Arranca el hilo con start() y vuelve a esperar al siguiente cliente.
 *
 * Ejecuta este Servidor UNA vez y después ejecuta el Cliente 2 o 3 veces.
 * Este servidor no termina nunca: páralo con el cuadrado rojo de la consola de Eclipse.
 */
public class Servidor {

	static final int PUERTO = 5003;

	public static void main(String[] args) {

		try {
			// 1. Se crea el ServerSocket
			ServerSocket ss = new ServerSocket(PUERTO);
			System.out.println("SERVIDOR MULTICLIENTE: escuchando en el puerto " + PUERTO + "...");

			int numCliente = 0;
			boolean seguir = true;    // siempre true: el servidor atiende clientes para siempre

			// 2. Bucle para aceptar conexiones de clientes
			while (seguir) {

				// accept() espera a un cliente. Cuando se conecta, devuelve su Socket
				Socket cliente = ss.accept();
				numCliente++;
				System.out.println("SERVIDOR: se ha conectado el cliente " + numCliente);

				// 3. Creamos el hilo que atenderá a este cliente, pasándole su Socket
				ServidorHilo hilo = new ServidorHilo(cliente, numCliente);

				// 4. Arrancamos el hilo con start() (NO con run()).
				//    El servidor no espera a que el hilo termine: vuelve arriba
				//    enseguida para esperar al siguiente cliente.
				hilo.start();
			}

			ss.close();

		} catch (IOException e) {
			System.out.println("SERVIDOR: error: " + e);
		}
	}
}
