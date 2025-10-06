/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1118;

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
        int casos = entrada.nextInt(), longitud, contador;
        boolean arreglo[];
        for (int i = 0; i < casos; i++) {
            contador = 0;
            longitud = entrada.nextInt();
            arreglo = new boolean[longitud];
            for (int j = 2; j <= longitud; j++) {
                for (int k = j-1; k < longitud; k += j) {
                    arreglo[k] = !arreglo[k];
                }
            }
            for (int j = 0; j < longitud; j++) {
                if (!arreglo[j]) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }

}
