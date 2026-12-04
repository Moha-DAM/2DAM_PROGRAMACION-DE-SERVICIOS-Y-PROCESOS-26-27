package PSP_UD03_Sockets_Ejemplo;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	public static void main(String[] args) throws IOException {
		 final int PUERTO = 5000;

	        // 1. Abrimos el puerto y esperamos
	        ServerSocket servidor = new ServerSocket(PUERTO);
	        System.out.println("Servidor esperando en el puerto " + PUERTO + "...");

	        // 2. El programa se PARA aquí hasta que llegue un cliente
	        Socket cliente = servidor.accept();
	        System.out.println("Cliente conectado desde " + cliente.getInetAddress());

	        // 3. Creamos los canales de entrada y salida
	        DataInputStream entrada = new DataInputStream(cliente.getInputStream());
	        DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());

	        // 4. Leemos el mensaje y respondemos
	        String mensaje = entrada.readUTF();
	        System.out.println("El cliente dice: " + mensaje);
	        salida.writeUTF("Recibido: " + mensaje.toUpperCase());

	        // 5. Cerramos: primero streams, después sockets
	        entrada.close();
	        salida.close();
	        cliente.close();
	        servidor.close();

	}

}
