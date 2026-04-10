package logica;

import modelo.Cita;
import java.util.ArrayList;

public class Ordenamientos {

    public static void burbuja(ArrayList<Cita> citas) {
        int n = citas.size();

        for (int i = 0; i < n - 1; i++) {

            boolean huboIntercambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                String horaActual = citas.get(j).getHora();
                String horaSiguiente = citas.get(j + 1).getHora();

                if (horaActual.compareTo(horaSiguiente) > 0) {
                    Cita temp = citas.get(j);
                    citas.set(j, citas.get(j + 1));
                    citas.set(j + 1, temp);
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) {
                break;
            }
        }
    }

    public static void seleccion(ArrayList<Cita> citas) {
        int n = citas.size();

        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < n; j++) {
                String horaJ = citas.get(j).getHora();
                String horaMenor = citas.get(indiceMenor).getHora();

                if (horaJ.compareTo(horaMenor) < 0) {
                    indiceMenor = j;
                }
            }

            if (indiceMenor != i) {
                Cita temp = citas.get(i);
                citas.set(i, citas.get(indiceMenor));
                citas.set(indiceMenor, temp);
            }
        }
    }

    public static void insercion(ArrayList<Cita> citas) {
        int n = citas.size();
        for (int i = 1; i < n; i++) {

            Cita citaActual = citas.get(i);
            int j = i - 1;

            while (j >= 0 && citas.get(j).getHora().compareTo(citaActual.getHora()) > 0) {
                citas.set(j + 1, citas.get(j));
                j--;
            }

            citas.set(j + 1, citaActual);
        }
    }
}
