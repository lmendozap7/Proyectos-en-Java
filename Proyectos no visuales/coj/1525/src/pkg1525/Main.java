package pkg1525;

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
        long filas = entrada.nextLong();
        long columnas = entrada.nextLong();
        long suma = 1;
        long vacas = 1;
        if (filas % 2 == 0 || columnas % 2 == 0) {
            System.out.println("0");
        } else {
            while (filas % 2 != 0 && columnas % 2 != 0) {
                filas = filas - (filas / 2 + 1);
                columnas = columnas - (columnas / 2 + 1);
                if (filas % 2 != 0 && columnas % 2 != 0) {
                    vacas *= 4;
                    suma += vacas;
                }
            }
            System.out.println(suma);
        }
    }
}
