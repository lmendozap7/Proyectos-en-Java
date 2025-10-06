/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2120;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int cantDistintos(String cadena) {
        int contador = 1;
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
        return contador;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int contador = 0;
        Scanner entrada = new Scanner(System.in);
        while (entrada.hasNext()) {
            String n = entrada.next();
            String m = entrada.next();
            for (int i = Integer.valueOf(n); i <= Integer.valueOf(m); i++) {
                if (cantDistintos(String.valueOf(i)) == String.valueOf(i).length()) {
                    contador++;
                }
            }
            System.out.println(contador);
            contador = 0;

        }
    }

}
