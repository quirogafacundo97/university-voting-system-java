package ejercicio6;

public class Alumno extends Persona {
	int materiasRendidas;
	boolean condicion;
	
	//Constructor de Alumno
	public Alumno(String nombre, int DNI, int materiasRendidas, boolean condicion){
		super(nombre, DNI);
		this.condicion = condicion;
		this.materiasRendidas = materiasRendidas;
		
	}
	
	//Verifica si el alumno cumple condiciones de votacion
	@Override
	public boolean puedeVotar() {
		return(condicion && materiasRendidas>=2);
	}
	
	//Motivo por el cual no puede votar
	@Override
	public String motivoNoVoto() {
		if(!condicion)
			return "No es alumno regular";
		if(materiasRendidas<2) {
			return "No rindio 2 materias en los ultimos 12 meses";
		}
		return "Autorizado";
	}
	
	@Override
	public String toString() {
		return super.toString() + " |Materias " + materiasRendidas; 
	}
}
