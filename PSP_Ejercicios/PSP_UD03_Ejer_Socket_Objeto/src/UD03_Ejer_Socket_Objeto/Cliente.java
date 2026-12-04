package UD03_Ejer_Socket_Objeto;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;


public class Cliente {

	public static void main(String[] args) throws  Exception {
		
		final int PUERTO = 5001 ;
		final String IP = "localhost" ;
		
		 // 1. Nos conectamos al servidor
        Socket socket = new Socket(IP, PUERTO);
        System.out.println("Conectado al servidor");

        // 2. Canales de objetos: primero el Output, despues el Input
        ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());

        // 3. Recibimos la persona del servidor
        Persona p = (Persona) entrada.readObject();
        System.out.println("Recibido del servidor: " + p);

        // 4. Modificamos dos datos
        p.setNombre("Carmen");
        p.setFechaNacimiento(1983, 1, 1);

        // 5. Devolvemos la persona al servidor
        salida.writeObject(p);
        System.out.println("Enviado al servidor:   " + p);

        // 6. Cerramos: primero los streams, despues el socket
        salida.close();
        entrada.close();
        socket.close();
	}

}
