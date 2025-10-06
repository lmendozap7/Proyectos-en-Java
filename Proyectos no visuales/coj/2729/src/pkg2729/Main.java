/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2729;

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
        int numero = entrada.nextInt();
        int arreglo[] = new int[50];
        arreglo[0] = 1;
        arreglo[1] = 0;
        for (int i = 2; i < arreglo.length; i++) {
            arreglo[i] = arreglo[i - 1] + arreglo[i - 2];
        }
        System.out.println(arreglo[numero] + " " + arreglo[numero + 1]);

    }
}
