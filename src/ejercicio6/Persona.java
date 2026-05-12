package ejercicio6;

public abstract class Persona {
	private String nombre;
	private int dni;
	
	//Constructor de Persona
	public Persona (String nombre, int dni){
		this.nombre = nombre;
		this.dni = dni;
	}
	
	
	public String getNombre() {
		return this.nombre;
	}
	
	public int getDni() {
		return this.dni;
	}
	
	//Determina si la persona está habilitada para votar
	public abstract boolean puedeVotar();
	
	//Motivo por el cual una persona no puede votar
	public abstract String motivoNoVoto();
	
	@Override
	public String toString() {
		return nombre + " DNI: " + dni;
	}
}
