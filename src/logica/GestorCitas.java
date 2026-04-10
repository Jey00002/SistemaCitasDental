package logica;

import modelo.Cita;
import java.util.ArrayList;

public class GestorCitas {

    private ArrayList<Cita> listaCitas;

    public GestorCitas() {
        this.listaCitas = new ArrayList<>();
    }

    public void agregarCita(Cita cita) {
        listaCitas.add(cita);
    }

    public ArrayList<Cita> obtenerCitas() {
        return listaCitas;
    }

    public void limpiarCitas() {
        listaCitas.clear();
    }
}
