package ejercicio6;

public class Test {

	public static void main(String[] args) {
		Facultad exactas = new Facultad();
		
		exactas.agregarPersona(new Alumno("Juan",123,3, true));
		
		exactas.agregarPersona(new Alumno("Ana", 456, 5, false));
		
		exactas.agregarPersona(new Docente("Carlos", 789, true));
		
		exactas.agregarPersona(new PersonalApoyo("Maria", 111));
		
		exactas.agregarPersona(new Alumno("Pedro", 101112, 3, true));
		
		exactas.agregarPersona(new Alumno("Mauricio", 131415, 5, true));
		
		exactas.agregarPersona(new Alumno("Diego", 161718, 4, true));
		
		//Muestra todos los alumnos autorizados a votar
		System.out.println("=== Alumnos habilitados ===");
		
		for(Alumno a : exactas.alumnosHabilitados()) {
		System.out.println(a);
		}
		
		//Dado el Id de una persona, devuelve su estado
		System.out.println(exactas.estadoPersona(456));
		
		//Porcentaje de Alumnos que votan
		System.out.println("Porcentaje de alumnos que pueden votar: " + exactas.porcentajeAlumnosVotan() + "%");
		
		//Porcentaje de Docentes que votan
		System.out.println("Porcentaje de docentes que pueden votar: " + exactas.porcentajeDocentesVotan() + "%");
	}
}
