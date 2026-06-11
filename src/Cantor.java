import java.util.*;
import javax.swing.*;
import javax.swing.table.*;

public abstract class Cantor {

    // Encabezados de las tablas
    private static String[] encabezados = {"B", "I", "N", "G", "O"};

    // Matriz que almacena las balotas sacadas
    private static int[][] balotas = new int[15][5];

    private static int totalBalotasSacadas;

    private static Random r = new Random();

    // Método que inicia las balotas como no sacadas
    public static void iniciar() {
        for (int c = 0; c < 5; c++) {
            for (int f = 0; f < 15; f++) {
                balotas[f][c] = 0;
            }
        }
        totalBalotasSacadas = 0;
    }

    // Método que simula sacar una balota aleatoria
    public static int sacarBalota() {
        int numero = 0;

        if (totalBalotasSacadas < 75) {
            boolean sacada = false;

            while (!sacada) {
                // Generar número entre 1 y 75
                numero = r.nextInt(75) + 1;

                // Calcular fila
                int f = numero % 15;
                if (f == 0) {
                    f = 15;
                }

                // Calcular columna
                int c = (numero - f) / 15;

                // Verificar si ya fue sacada
                if (balotas[f - 1][c] == 0) {
                    sacada = true;
                    balotas[f - 1][c] = numero;
                    totalBalotasSacadas++;
                }
            }
        }

        return numero;
    }

    // Método para mostrar las balotas en un JTable
    public static void mostrarBalotas(JTable tbl) {
        int f = balotas.length;
        int c = balotas[0].length;

        String[][] m = new String[f][c];

        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                if (balotas[i][j] == 0) {
                    m[i][j] = "";
                } else {
                    m[i][j] = String.valueOf(balotas[i][j]);
                }
            }
        }

        tbl.setModel(new DefaultTableModel(m, encabezados));
    }

    // Verifica si una balota ya fue sacada
    public static boolean verificarSacada(int numero) {
        if (totalBalotasSacadas == 0) {
            return false;
        }

        int f = numero % 15;
        if (f == 0) {
            f = 15;
        }

        int c = (numero - f) / 15;

        return balotas[f - 1][c] != 0;
    }

    // Devuelve los encabezados
    public static String[] obtenerEncabezados() {
        return encabezados;
    }

    // Devuelve la matriz de balotas
    public static int[][] obtenerBalotas() {
        return balotas;
    }

    // Devuelve la cantidad de balotas sacadas
    public static int obtenerTotalBalotasSacadas() {
        return totalBalotasSacadas;
    }
}