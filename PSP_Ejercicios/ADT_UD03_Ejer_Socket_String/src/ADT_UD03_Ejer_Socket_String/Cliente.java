package ADT_UD03_Ejer_Socket_String;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Cliente {

	public static void main(String[] args) {
		
		final int  PUERTO = 5000;
		String ipServidor = "localhost" ;

		try {		
			Socket miCliente = new Socket(ipServidor, PUERTO);
			System.out.println("Conexion realizada con el servidor");
			
			DataOutputStream salida = new DataOutputStream(miCliente.getOutputStream());
			DataInputStream entrada = new DataInputStream(miCliente.getInputStream());
			
			//Enviar mensaje al servidor
			 salida.writeUTF("Hola servidor, soy un cliente");
			
		   //Leer y mostrar la respuesta
            String respuesta = entrada.readUTF();
            System.out.println(respuesta);
            
            
	            
		} catch (IOException e) {		
			e.printStackTrace();
		}
		
		
	}

}
