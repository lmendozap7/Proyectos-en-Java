/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2732;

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
        for (int i = 0; i < casos; i++) {
            String cadena = entrada.next();
            char arreglo[] = cadena.toCharArray();
            for (int j = 0; j < arreglo.length; j++) {
                if (Character.isLowerCase(arreglo[j])) {
                    arreglo[j] = Character.toUpperCase(arreglo[j]);
                } else {
                    arreglo[j] = Character.toLowerCase(arreglo[j]);
                }
            }
            System.out.println(Arrays.toString(arreglo));
        }
    }

}
