public class MatrizManipulacion {

    public int[][] declararEInicializarMatriz() {
        int[][] matriz = {
            {7, 29, 1},
            {8, 5, 4}
        };
        return matriz;
    }

    public int calcularSuma(int[][] matriz) {
        int suma = 0;
        for (int[] fila : matriz) {
            for (int elemento : fila) {
                suma += elemento;
            }
        }
        return suma;
    }

    public double calcularPromedio(int[][] matriz) {
        int suma = calcularSuma(matriz);
        int contadorElementos = 0;
        for (int[] fila : matriz) {
            contadorElementos += fila.length;
        }
        return (contadorElementos > 0) ? (double) suma / contadorElementos : 0.0;
    }

    public int[][] rotarMatriz90Grados(int[][] matriz) {
        int filasOriginales = matriz.length;
        int columnasOriginales = matriz[0].length;
        int[][] matrizRotada = new int[columnasOriginales][filasOriginales];

        for (int i = 0; i < filasOriginales; i++) {
            for (int j = 0; j < columnasOriginales; j++) {
                matrizRotada[j][filasOriginales - 1 - i] = matriz[i][j];
            }
        }
        return matrizRotada;
    }

    public int[][] reflejarMatrizHorizontal(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        int[][] matrizReflejada = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matrizReflejada[i][j] = matriz[i][columnas - 1 - j];
            }
        }
        return matrizReflejada;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int elemento : fila) {
                System.out.print(elemento + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MatrizManipulacion mm = new MatrizManipulacion();
        int[][] matrizOriginal = mm.declararEInicializarMatriz();

        System.out.println("1. Matriz Original (2x3):");
        imprimirMatriz(matrizOriginal);

        System.out.println("\n2. Suma total: " + mm.calcularSuma(matrizOriginal));
        System.out.printf("3. Promedio: %.2f\n", mm.calcularPromedio(matrizOriginal));

        System.out.println("\n4. Rotación 90° Horario (3x2):");
        imprimirMatriz(mm.rotarMatriz90Grados(matrizOriginal));

        System.out.println("\n5. Reflexión Horizontal:");
        imprimirMatriz(mm.reflejarMatrizHorizontal(matrizOriginal));
    }
}
