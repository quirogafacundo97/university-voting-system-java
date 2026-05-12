package ejercicio6;
import java.util.ArrayList;

public class Facultad {
	private ArrayList<Persona> personas;
	
	public Facultad() {
		personas = new ArrayList<>();
	}
	
	public ArrayList<Alumno> alumnosHabilitados(){
		ArrayList<Alumno> listaAlumnos = new ArrayList<>();
		for(Persona p : personas) {
			
			if(p instanceof Alumno && p.puedeVotar()) {
				listaAlumnos.add((Alumno)p);
			}
		}
		
		return listaAlumnos;
	}
	
	/*public ArrayList<Docente> docentesHabilitados(){
		ArrayList<Docente> listaDocentes = new ArrayList<>();
		for (Persona p : personas) {
			if(p instanceof Docente && p.puedeVotar()) {
				listaDocentes.add((Docente)p);
			}
		}
		
		return listaDocentes;
	}
	
	public ArrayList<PersonalApoyo> personalHabilitado(){
		ArrayList<PersonalApoyo> listaPersonal = new ArrayList<>();
		
		for(Persona p : personas) {
			if(p instanceof PersonalApoyo) {
				listaPersonal.add((PersonalApoyo)p);
			}
		}
		
		return listaPersonal;
	}*/
	
	// Metodo que devuelve el estado de una persona
	public String estadoPersona(int DNI) {
		for(Persona p : personas) {
			if(p.getDni() == DNI) {
				if(p.puedeVotar()) {
					return p + " | Puede votar";
				}
				else {
					return p + " | No autorizado " + p.motivoNoVoto();
				}
			}
		}
		
		return "Persona no encontrada";
	}
	//Porcentaje de alumnos que votan con respecto al total de alumnos
	public double porcentajeAlumnosVotan() {
		int cant = 0;
		int cantAutorizados = 0;
		for(Persona p : personas) {
			if(p instanceof Alumno) {
				cant++;
			
				if(p.puedeVotar()) {
				cantAutorizados++;
				}
			}
		}
		if(cant==0) {
			return 0;
		}
		double porcentaje=(double)cantAutorizados*100/cant;
		return porcentaje;
	}
	
	
	//Porcentaje de docentes que votan con respecto al total de docentes.
	public double porcentajeDocentesVotan() {
		int cant=0;
		int cantAutorizados=0;
		for(Persona p: personas) {
			if(p instanceof Docente) {
				cant++;
			
				if(p.puedeVotar()) {
				cantAutorizados++;
				}
			}
		}
		if(cant==0) {
			return 0;
		}
		double porcentaje = (double)cantAutorizados * 100/cant;
		return porcentaje;
	}
	
	public void agregarPersona(Persona p) {
		personas.add(p);
	}
	
}
