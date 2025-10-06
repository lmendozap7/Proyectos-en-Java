package pkg2105;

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
        int filas = entrada.nextInt();
        int columnas = entrada.nextInt(), contador = 0;
        char[] arreglo;
        String[][] isla = new String[filas][columnas];
        for (int i = 0; i < filas; i++) {
            arreglo = entrada.next().toCharArray();
            for (int j = 0; j < columnas; j++) {
                isla[i][j] = String.valueOf(arreglo[j]);
            }
        }
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (isla[i][j].equals("+")) {
                    if (j - 1 >= 0) {
                        if (isla[i][j - 1].equals("-")) {
                            contador++;
                        } else if (j + 1 < columnas) {
                            if (isla[i][j + 1].equals("-")) {
                                contador++;
                            } else if (i - 1 >= 0) {
                                if (isla[i - 1][j].equals("-")) {
                                    contador++;
                                } else if (i + 1 < filas) {
                                    if (isla[i + 1][j].equals("-")) {
                                        contador++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        System.out.println(contador);
    }
}
