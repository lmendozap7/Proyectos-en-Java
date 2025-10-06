/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2091;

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
        int contador = 1;
        for (int i = 0; i < casos; i++) {
            String cadena = entrada.next();
            char[] arreglo = new char[cadena.length()];
            for (int j = 0; j < arreglo.length; j++) {
                arreglo[j] = cadena.charAt(j);
            }
            Arrays.sort(arreglo);
            for (int j = 0; j < arreglo.length - 1; j++) {
                if (arreglo[j] < arreglo[j + 1]) {
                    contador++;
                }
            }
            System.out.println(contador);
            contador = 1;
        }
    }

}
