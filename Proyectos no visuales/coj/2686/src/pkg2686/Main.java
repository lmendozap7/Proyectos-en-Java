/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2686;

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
        int lineas = Integer.valueOf(entrada.nextLine());
        for (int i = 0; i < lineas; i++) {
            String[] arreglo = entrada.nextLine().split(" ");
            for (int j = 0; j < arreglo.length; j++) {
                StringBuilder palabra = new StringBuilder(arreglo[j]);
                while (palabra.toString().endsWith("s")||palabra.toString().endsWith("S")) {
                    palabra.deleteCharAt(palabra.length() - 1);
                }
                if (j == arreglo.length - 1) {
                    System.out.print(palabra.toString().toUpperCase());
                } else {
                    System.out.print(palabra.toString().toUpperCase() + " ");
                }
            }
            System.out.println();
        }
    }

}
