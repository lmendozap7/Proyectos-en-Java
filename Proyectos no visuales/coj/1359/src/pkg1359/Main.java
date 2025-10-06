package pkg1359;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cantEquipos, problemas, puntos = 0, correcto = 1, matriz[][];
        while (true) {
            cantEquipos = entrada.nextInt();
            problemas = entrada.nextInt();
            if (cantEquipos == 0 && problemas == 0) {
                break;
            }
            matriz = new int[cantEquipos][problemas];
            for (int i = 0; i < cantEquipos; i++) {
                entrada.next();
                for (int j = 0; j < problemas; j++) {
                    matriz[i][j] = entrada.nextInt();
                }
            }
            if (A(matriz, cantEquipos, problemas)) {
                puntos += 1;
            }
            if (B(matriz, cantEquipos, problemas)) {
                puntos += 2;
            }
            if (C(matriz, cantEquipos, problemas)) {
                puntos += 2;
            }

            System.out.println("Contest " + correcto + ": " + puntos);
            puntos = 0;
            correcto++;

        }
    }

    public static boolean A(int[][] matriz, int fila, int col) {
        int ind = 0, cont = 0;
        boolean band = false, band1 = false;
        while (ind < col) {
            for (int i = 0; i < fila; i++) {
                if (matriz[i][ind] == 1) {
                    band = true;
                    break;
                }
            }
            if (band) {
                cont++;
            }
            band = false;
            ind++;
        }
        if (cont == col) {
            band1 = true;
        }
        return band1;
    }

    public static boolean B(int[][] matriz, int fila, int col) {
        int cont = 0, temp;
        for (int i = 0; i < fila; i++) {
            temp = 0;
            for (int j = 0; j < col; j++) {
                if (matriz[i][j] == 1) {
                    temp++;
                }
                if (temp >= 2) {
                    cont++;
                    break;
                }
            }
        }
        return cont * 100 / fila > 90;
    }

    public static boolean C(int[][] matriz, int fila, int col) {
        int temp;
        for (int i = 0; i < fila; i++) {
            temp = 0;
            for (int j = 0; j < col; j++) {
                if (matriz[i][j] == 1) {
                    temp++;
                }
            }
            if (temp == col) {
                return false;
            }
        }
        return true;
    }
}
