package PSP_UD03_Sockets_Ejemplo;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Cliente {

	public static void main(String[] args) throws IOException {
		 final int PUERTO = 5000;
		 String ipServidor = "localhost" ;
		 
		 
		  // 1. Nos conectamos: IP (o nombre) + puerto
        Socket socket = new Socket(ipServidor, PUERTO);

        // 2. Canales
        DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
        DataInputStream entrada = new DataInputStream(socket.getInputStream());

        // 3. Enviamos y esperamos la respuesta
        salida.writeUTF("hola servidor");
        String respuesta = entrada.readUTF();
        System.out.println("El servidor responde: " + respuesta);

        // 4. Cerramos
        salida.close();
        entrada.close();
        socket.close();

	}

}
