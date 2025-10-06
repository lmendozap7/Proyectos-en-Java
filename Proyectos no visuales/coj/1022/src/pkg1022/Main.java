/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1022;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    public static int burbuja(int[] a) {
        int contador = 0;
        for (int i = 1; i < a.length; i++) {
            for (int j = 0; j < a.length - i; j++) {
                if (a[j] > a[j + 1]) {
                    contador++;
                    int aux = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = aux;
                }
            }
        }
        return contador;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            int longitud = entrada.nextInt();
            int arreglo[] = new int[longitud];
            for (int j = 0; j < longitud; j++) {
                arreglo[j] = entrada.nextInt();
            }
            System.out.println("Optimal train swapping takes " + burbuja(arreglo) + " swaps.");
        }
    }

}
