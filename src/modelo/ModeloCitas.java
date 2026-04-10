package modelo;

/**
 * MODELO (MVC)
 *
 * Esta clase almacena y administra los datos de citas.
 * Se usa una matriz String[][] donde:
 * columna 0 = ID
 * columna 1 = Nombre
 * columna 2 = Edad
 * columna 3 = Hora (HH:MM)
 */
public class ModeloCitas {

    private static final int COLUMNAS = 4;
    private final String[][] citas;
    private final int capacidad;
    private int contadorCitas;
    private int siguienteId;

    public ModeloCitas(int capacidad) {
        this.capacidad = capacidad;
        this.citas = new String[capacidad][COLUMNAS];
        this.contadorCitas = 0;
        this.siguienteId = 1;
    }

    public boolean registrarCita(String nombre, String edad, String hora) {
        if (contadorCitas >= capacidad) {
            return false;
        }

        citas[contadorCitas][0] = String.valueOf(siguienteId);
        citas[contadorCitas][1] = nombre;
        citas[contadorCitas][2] = edad;
        citas[contadorCitas][3] = hora;

        contadorCitas++;
        siguienteId++;
        return true;
    }

    public void limpiarCitas() {
        for (int i = 0; i < contadorCitas; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                citas[i][j] = null;
            }
        }
        contadorCitas = 0;
        siguienteId = 1;
    }

    public String[][] getMatrizInterna() {
        return citas;
    }

    public int getContadorCitas() {
        return contadorCitas;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public String[][] obtenerCitasActivas() {
        String[][] copia = new String[contadorCitas][COLUMNAS];
        for (int i = 0; i < contadorCitas; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                copia[i][j] = citas[i][j];
            }
        }
        return copia;
    }
}
