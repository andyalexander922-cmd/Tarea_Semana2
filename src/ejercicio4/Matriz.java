package ejercicio4;

public class Matriz {

    int[][] datos;
    int filas;
    int columnas;

    public Matriz(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.datos = new int[filas][columnas];
        llenarAleatorio();
    }

    public Matriz(int[][] datos) {
        this.datos = datos;
        this.filas = datos.length;
        this.columnas = datos[0].length;
    }

    private void llenarAleatorio() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                this.datos[i][j] = (int) (Math.random() * 11);
            }
        }
    }

    public void mostrar() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(datos[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public int getFilas() {
        return filas;
    }

    public int getCols() {
        return columnas;
    }

    public int[][] getDatos() {
        return datos;
    }

    public static Matriz sumar(Matriz a, Matriz b) {
        int[][] res = new int[a.filas][a.columnas];
        for (int i = 0; i < a.filas; i++) {
            for (int j = 0; j < a.columnas; j++) {
                res[i][j] = a.datos[i][j] + b.datos[i][j];
            }
        }
        return new Matriz(res);
    }

    public static Matriz restar(Matriz a, Matriz b) {
        int[][] res = new int[a.filas][a.columnas];
        for (int i = 0; i < a.filas; i++) {
            for (int j = 0; j < a.columnas; j++) {
                res[i][j] = a.datos[i][j] - b.datos[i][j];
            }
        }
        return new Matriz(res);
    }

    public static Matriz multiplicar(Matriz a, Matriz b) {
        int[][] res = new int[a.filas][b.columnas];
        for (int i = 0; i < a.filas; i++) {
            for (int j = 0; j < b.columnas; j++) {
                for (int k = 0; k < a.columnas; k++) {
                    res[i][j] += a.datos[i][k] * b.datos[k][j];
                }
            }
        }
        return new Matriz(res);
    }

    public static Matriz trasponer(Matriz m) {
        int[][] res = new int[m.columnas][m.filas];
        for (int i = 0; i < m.filas; i++) {
            for (int j = 0; j < m.columnas; j++) {
                res[j][i] = m.datos[i][j];
            }
        }
        return new Matriz(res);
    }
}
