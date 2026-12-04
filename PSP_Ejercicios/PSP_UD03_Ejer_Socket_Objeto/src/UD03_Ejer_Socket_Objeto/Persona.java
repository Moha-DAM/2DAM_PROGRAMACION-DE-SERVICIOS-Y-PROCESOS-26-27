package UD03_Ejer_Socket_Objeto;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


public class Persona implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String nif ;
	private String nombre ;
	private String apellido ;
	private Date fechaNacimiento;
	private char genero ;
	
	
	public Persona() {}
	
		
	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public char getGenero() {
		return genero;
	}

	public void setGenero(char genero) {
		this.genero = genero;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	 // Setter especial: recibe anio, mes y dia y lo convierte en un Date
    public void setFechaNacimiento(int anio, int mes, int dia) {
        Calendar calendario = Calendar.getInstance();
        calendario.set(anio, mes - 1, dia);   //en Calendar los meses van de 0 a 11
        this.fechaNacimiento = calendario.getTime();
    }
       
	@Override
	public String toString() {
		
		 // Formatea la fecha para que se vea legible
		 SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
		 
		return  "nif = " + nif 
				+" | nombre = " + nombre 
				+" | apellido = " + apellido 
				+" | fechaNacimiento = "+ formato.format(fechaNacimiento)
				+" | genero = " + genero;
	}
	
	
	

}
