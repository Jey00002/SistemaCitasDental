package logica;

/**
 * Algoritmos de ordenamiento para la matriz de citas.
 *
 * La columna usada para comparar es la 3 (hora), con formato HH:MM.
 */
public class Ordenamientos {

    private static final int COL_HORA = 3;

    public static void burbuja(String[][] citas, int n) {
        for (int i = 0; i < n - 1; i++) {
            boolean intercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (compararHora(citas[j][COL_HORA], citas[j + 1][COL_HORA]) > 0) {
                    intercambiarFilas(citas, j, j + 1);
                    intercambio = true;
                }
            }
            if (!intercambio) {
                break;
            }
        }
    }

    public static void seleccion(String[][] citas, int n) {
        for (int i = 0; i < n - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < n; j++) {
                if (compararHora(citas[j][COL_HORA], citas[menor][COL_HORA]) < 0) {
                    menor = j;
                }
            }
            if (menor != i) {
                intercambiarFilas(citas, i, menor);
            }
        }
    }

    public static void insercion(String[][] citas, int n) {
        for (int i = 1; i < n; i++) {
            String[] actual = copiarFila(citas[i]);
            int j = i - 1;

            while (j >= 0 && compararHora(citas[j][COL_HORA], actual[COL_HORA]) > 0) {
                copiarFilaA(citas[j], citas[j + 1]);
                j--;
            }
            copiarFilaA(actual, citas[j + 1]);
        }
    }

    public static void shell(String[][] citas, int n) {
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                String[] temp = copiarFila(citas[i]);
                int j = i;

                while (j >= gap && compararHora(citas[j - gap][COL_HORA], temp[COL_HORA]) > 0) {
                    copiarFilaA(citas[j - gap], citas[j]);
                    j -= gap;
                }
                copiarFilaA(temp, citas[j]);
            }
        }
    }

    public static void quickSort(String[][] citas, int inicio, int fin) {
        if (inicio >= fin) {
            return;
        }

        int pivote = particionar(citas, inicio, fin);
        quickSort(citas, inicio, pivote - 1);
        quickSort(citas, pivote + 1, fin);
    }

    private static int particionar(String[][] citas, int inicio, int fin) {
        String horaPivote = citas[fin][COL_HORA];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (compararHora(citas[j][COL_HORA], horaPivote) <= 0) {
                i++;
                intercambiarFilas(citas, i, j);
            }
        }

        intercambiarFilas(citas, i + 1, fin);
        return i + 1;
    }

    private static int compararHora(String h1, String h2) {
        return h1.compareTo(h2);
    }

    private static void intercambiarFilas(String[][] matriz, int a, int b) {
        String[] temp = matriz[a];
        matriz[a] = matriz[b];
        matriz[b] = temp;
    }

    private static String[] copiarFila(String[] fila) {
        return new String[]{fila[0], fila[1], fila[2], fila[3]};
    }

    private static void copiarFilaA(String[] origen, String[] destino) {
        destino[0] = origen[0];
        destino[1] = origen[1];
        destino[2] = origen[2];
        destino[3] = origen[3];
    }
}
