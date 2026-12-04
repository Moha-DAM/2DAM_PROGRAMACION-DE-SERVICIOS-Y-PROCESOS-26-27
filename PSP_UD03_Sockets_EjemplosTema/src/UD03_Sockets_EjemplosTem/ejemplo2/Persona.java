package UD03_Sockets_EjemplosTem.ejemplo2;

import java.io.Serializable;

/**
 * EJEMPLO 2 - LA CLASE QUE VIAJA POR LA RED
 *
 * Para poder enviar un objeto por un socket, su clase tiene que
 * implementar Serializable. Serializar = convertir el objeto en bytes
 * para enviarlo; el otro lado lo vuelve a convertir en objeto.
 *
 * Si se te olvida "implements Serializable" -> NotSerializableException.
 *
 * El cliente y el servidor tienen que usar LA MISMA clase
 * (mismo paquete y mismo nombre: ejemplo2.Persona).
 */
public class Persona implements Serializable {

	// Número de versión de la clase. Si no lo pones, Eclipse da un aviso amarillo.
	private static final long serialVersionUID = 1L;

	private String nombre;
	private int edad;

	public Persona(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
	}
}
