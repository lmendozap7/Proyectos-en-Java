/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2166;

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
        int casos = entrada.nextInt(), contador, cantidad, numero;
        int arreglo[];
        for (int i = 0; i < casos; i++) {
            contador = 0;
            cantidad = entrada.nextInt();
            numero = entrada.nextInt();
            arreglo = new int[cantidad];
            for (int j = 0; j < cantidad; j++) {
                arreglo[j] = entrada.nextInt();
            }
            for (int j = 0; j < cantidad; j++) {
                if (arreglo[j] > 0) {
                    if (arreglo[j] >= arreglo[numero - 1]) {
                        contador++;
                    }
                }

            }
            System.out.println(contador);
        }
    }

}
