/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2432;

import java.util.Arrays;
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
        while (true) {
            int cantidad = entrada.nextInt();
            if (cantidad == 0) {
                break;
            }
            if (cantidad == 1) {
                System.out.printf("%.1f\n", entrada.nextDouble());
            } else {
                int arreglo[] = new int[cantidad];
                for (int i = 0; i < cantidad; i++) {
                    arreglo[i] = entrada.nextInt();
                }
                Arrays.sort(arreglo);
                int posMedia = (arreglo.length - 1) / 2;
                if (arreglo.length % 2 != 0) {
                    System.out.printf("%.1f\n", (double) arreglo[arreglo.length / 2]);
                } else {
                    System.out.printf("%.1f\n", (double) (arreglo[posMedia] + arreglo[posMedia + 1]) / 2);
                }
            }
        }
    }
}
