/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2976;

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
            int arreglo[] = new int[cantidad];
            for (int i = 0; i < cantidad; i++) {
                arreglo[i] = entrada.nextInt();
            }
            boolean bandera = false;
            for (int i = 0; i < arreglo.length; i++) {
                int primera = 0;
                for (int j = 0; j < i; j++) {
                    primera += arreglo[j];
                }
                int segunda = 0;
                for (int j = i; j < arreglo.length; j++) {
                    segunda += arreglo[j];
                }
                if (primera == segunda) {
                    System.out.println("Sam stops at position " + i + " and Ella stops at position " + (i + 1) + ".");
                    bandera = true;
                    break;
                }
            }
            if (!bandera) {
                System.out.println("No equal partitioning.");
            }
        }
    }

}
