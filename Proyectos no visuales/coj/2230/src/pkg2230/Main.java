/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2230;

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
        int longitud = entrada.nextInt();
        int primero[] = new int[longitud];
        int segundo[] = new int[longitud];
        for (int i = 0; i < longitud; i++) {
            primero[i] = entrada.nextInt();
        }
        for (int i = 0; i < longitud; i++) {
            segundo[i] = entrada.nextInt();
        }
        Arrays.sort(primero);
        Arrays.sort(segundo);
        int suma = 0;
        for (int i = 0; i < longitud; i++) {
            suma += primero[i] * segundo[longitud - (i + 1)];
        }
        System.out.println(suma);
    }

}
