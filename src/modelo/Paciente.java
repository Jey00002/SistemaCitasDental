package modelo;

public class Paciente {

    private int id;
    private String nombre;
    private int edad;
    private static int contadorId = 1;

    public Paciente(String nombre, int edad) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Paciente{id=" + id + ", nombre='" + nombre + "', edad=" + edad + "}";
    }
}
