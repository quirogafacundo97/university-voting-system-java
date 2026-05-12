package ejercicio6;

public class PersonalApoyo extends Persona {
	public PersonalApoyo(String nombre, int DNI) {
		super(nombre, DNI);
	}
	
	public boolean puedeVotar() {
		return true;
	}
	
	public String motivoNoVoto() {
		return "Autorizado";
	}
}
