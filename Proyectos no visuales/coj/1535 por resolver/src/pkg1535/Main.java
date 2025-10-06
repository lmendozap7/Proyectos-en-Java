/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1535;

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
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            int[] arreglo = new int[10];
            for (int j = 0; j < 10; j++) {
                arreglo[j] = entrada.nextInt();
            }
            int adelante[] = arreglo;
            Arrays.sort(adelante);
            int detras[] = arreglo;
            Arrays.sort(detras, 9, 0);

        }
    }

}
