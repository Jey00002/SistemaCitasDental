package controlador;

import logica.Ordenamientos;
import modelo.ModeloCitas;

/**
 * CONTROLADOR (MVC)
 *
 * Recibe acciones de la vista y coordina el modelo.
 * También llama a los algoritmos de ordenamiento.
 */
public class ControladorCitas {

    private final ModeloCitas modelo;

    public ControladorCitas(ModeloCitas modelo) {
        this.modelo = modelo;
    }

    public boolean registrarCita(String nombre, String edad, String hora) {
        return modelo.registrarCita(nombre, edad, hora);
    }

    public void limpiarCitas() {
        modelo.limpiarCitas();
    }

    public String[][] obtenerCitasActivas() {
        return modelo.obtenerCitasActivas();
    }

    public int getCantidadCitas() {
        return modelo.getContadorCitas();
    }

    public int getCapacidad() {
        return modelo.getCapacidad();
    }

    // Cada algoritmo se expone en su propio método para facilitar la explicación en clase.
    public void ordenarBurbuja() {
        Ordenamientos.burbuja(modelo.getMatrizInterna(), modelo.getContadorCitas());
    }

    public void ordenarSeleccion() {
        Ordenamientos.seleccion(modelo.getMatrizInterna(), modelo.getContadorCitas());
    }

    public void ordenarInsercion() {
        Ordenamientos.insercion(modelo.getMatrizInterna(), modelo.getContadorCitas());
    }

    public void ordenarShell() {
        Ordenamientos.shell(modelo.getMatrizInterna(), modelo.getContadorCitas());
    }

    public void ordenarQuickSort() {
        Ordenamientos.quickSort(modelo.getMatrizInterna(), 0, modelo.getContadorCitas() - 1);
    }
}
