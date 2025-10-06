/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1324;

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
        int arreglo[] = new int[9];
        int total = 0;
        for (int i = 0; i < 9; i++) {
            arreglo[i] = entrada.nextInt();
            total += arreglo[i];
        }
        total = total - 100;
        int enano1 = 0;
        int enano2 = 0;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (arreglo[i] != arreglo[j] && arreglo[i] + arreglo[j] == total) {
                    enano1 = arreglo[i];
                    enano2 = arreglo[j];
                }
            }
        }
        Arrays.sort(arreglo);
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] != enano1 && arreglo[i] != enano2) {
                System.out.println(arreglo[i]);
            }
        }

    }

}
