/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1597;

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
        int sumatoria, total, altos, bajos, cantidad, arreglo[];
        while (true) {
            sumatoria = 0;
            total = 0;
            altos = entrada.nextInt();
            bajos = entrada.nextInt();
            cantidad = entrada.nextInt();
            if (altos == 0 && bajos == 0 && cantidad == 0) {
                break;
            }
            arreglo = new int[cantidad];
            for (int i = 0; i < cantidad; i++) {
                arreglo[i] = entrada.nextInt();
            }
            Arrays.sort(arreglo);
            for (int i = bajos; i < arreglo.length - altos; i++) {
                sumatoria += arreglo[i];
                total++;
            }
            System.out.printf("%.6f\n", (double) sumatoria / total);
        }
    }

}
