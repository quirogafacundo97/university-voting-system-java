# university-voting-system-java
Sistema de votación universitaria desarrollado en Java utilizando herencia y polimorfismo.

Academic project developed in Java applying Object-Oriented Programming concepts.

## Description

This system simulates a university voting process where:

- Students contribute 1 vote
- Teachers and support staff contribute 3 votes

The system validates whether a person is authorized to vote according to specific rules.

## Concepts Applied

- Inheritance
- Polymorphism
- Abstract classes
- Method overriding
- Encapsulation
- ArrayList collections
- Object-Oriented Programming (OOP)

## Functionalities

- List of authorized students
- Validation of voting eligibility
- Search person status by DNI
- Student voting percentage
- Teacher voting percentage

## Project Structure

```text
src/
 └── ejercicio6/
      ├── Persona.java
      ├── Alumno.java
      ├── Docente.java
      ├── PersonalApoyo.java
      ├── Facultad.java
      └── Test.java
```

## Technologies

- Java
- Eclipse IDE

## Example Output

```text
Juan DNI: 123 | Materias: 3
Pedro DNI: 101112 | Materias: 3

Ana DNI: 456 | No autorizado: No es alumno regular

Porcentaje de alumnos que pueden votar: 80.0%
```

## Author

Facundo Quiroga
