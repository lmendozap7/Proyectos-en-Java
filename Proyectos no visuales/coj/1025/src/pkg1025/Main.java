/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1025;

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
        int cantidad = entrada.nextInt();
        int arreglo[] = new int[cantidad];
        int suma = 0;
        for (int i = 0; i < cantidad; i++) {
            arreglo[i] = entrada.nextInt();
        }
        Arrays.sort(arreglo);
        for (int i = 0; i <= cantidad / 2; i++) {
            if (arreglo[i] % 2 == 0) {
                suma += arreglo[i] / 2 + 1;
            } else {
                suma += (arreglo[i] + 1) / 2;
            }
        }
        System.out.println(suma);
    }

}
