import java.util.Random;
import javax.swing.*;
import javax.swing.table.*;

public class Tabla {

    // Generador de números aleatorios
    private Random r;

    // Matriz para la tabla
    private int[][] tabla;

    public Tabla(int numero) {
        /* 
         * La semilla del generador de números aleatorios
         * depende de la hora de instancia del objeto
         * y del número del jugador
         */
        r = new Random(System.currentTimeMillis() * numero);

        // Generar la tabla
        tabla = new int[5][5];

        for (int c = 0; c < 5; c++) {
            for (int f = 0; f < 5; f++) {
                tabla[f][c] = 0;

                // Ubicación diferente del centro de la tabla
                if (f != 2 || c != 2) {
                    while (tabla[f][c] == 0) {
                        numero = (c * 15) + r.nextInt(15) + 1;

                        if (!verificarNumero(numero, c)) {
                            tabla[f][c] = numero;
                        }
                    }
                }
            }
        }
    }

    // Método que verifica que un número no esté repetido
    private boolean verificarNumero(int numero, int columna) {
        int f = 0;
        boolean encontrado = false;

        while (f < 5 && !encontrado) {
            if (tabla[f][columna] == numero) {
                encontrado = true;
            } else {
                f++;
            }
        }

        return encontrado;
    }

    // Método que devuelve los valores de la tabla
    public int[][] obtenerTabla() {
        return tabla;
    }

    // Método que muestra los datos en un JTable
    public void mostrar(JTable tbl) {
        int f = tabla.length;
        int c = tabla[0].length;

        // Convertir enteros a texto
        String[][] m = new String[f][c];

        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                if (i != 2 || j != 2) {
                    m[i][j] = String.valueOf(tabla[i][j]);

                    if (Cantor.verificarSacada(tabla[i][j])) {
                        m[i][j] += "*";
                    }
                }
            }
        }

        tbl.setModel(new DefaultTableModel(m, Cantor.obtenerEncabezados()));
    }

    // Verifica si hay BINGO (toda la tabla completa)
    public boolean verificarBingo() {
        int[][] balotas = Cantor.obtenerBalotas();

        for (int f = 0; f < 5; f++) {
        for (int c = 0; c < 5; c++) {

                // Ignorar el centro
                if (f == 2 && c == 2) continue;

                boolean encontrado = false;

                for (int i = 0; i < 15; i++) {
                    if (tabla[f][c] == balotas[i][c]) {
                        encontrado = true;
                        break;
                    }
                }

                if (!encontrado) {
                    return false;
                }
            }
        }

        return true;
    }

    // Verifica si hay BINGUITO (fila o columna)
    public boolean verificarBinguito() {
        int[][] balotas = Cantor.obtenerBalotas();

        // Verificar filas
        for (int f = 0; f < 5; f++) {
            boolean filaCompleta = true;

            for (int c = 0; c < 5; c++) {

                if (f == 2 && c == 2) continue;

                boolean encontrado = false;

                for (int i = 0; i < 15; i++) {
                    if (tabla[f][c] == balotas[i][c]) {
                        encontrado = true;
                        break;
                    }
                }

                if (!encontrado) {
                    filaCompleta = false;
                    break;
                }
            }

            if (filaCompleta) return true;
        }

        // Verificar columnas
        for (int c = 0; c < 5; c++) {
            boolean columnaCompleta = true;

            for (int f = 0; f < 5; f++) {

                if (f == 2 && c == 2) continue;

                boolean encontrado = false;

                for (int i = 0; i < 15; i++) {
                    if (tabla[f][c] == balotas[i][c]) {
                        encontrado = true;
                        break;
                    }
                }

                if (!encontrado) {
                    columnaCompleta = false;
                    break;
                }
            }

            if (columnaCompleta) return true;
        }

        return false;
    }
}