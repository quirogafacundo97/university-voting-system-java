package ejercicio6;

public class Docente extends Persona{
	private boolean cargoRegular;
	
	// Constructor de Docente
	public Docente(String nombre, int DNI, boolean cargoRegular) {
		super(nombre, DNI);
		this.cargoRegular = cargoRegular;
	}
	
	//Verifica si el docente cumple condiciones de votacion
	@Override
	public boolean puedeVotar() {
		return cargoRegular;
	}
	
	//Motivo por el cual un docente no puede votar
	@Override
	public String motivoNoVoto() {
		if(!cargoRegular) {
			return "No tiene cargo regular en ninguna asignatura";
		}
		
		return "Autorizado";
		
	}
	
	@Override
	public String toString() {
		return super.toString() + " Cargo regular: " + cargoRegular;
	}

}
