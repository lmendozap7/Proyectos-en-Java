/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3073;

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
        int casos = entrada.nextByte();
        for (int i = 0; i < casos; i++) {
            String cadena = entrada.next();
            int longitud = cadena.length();
            if (longitud < 11) {
                System.out.println(cadena);
            } else {
                System.out.println(String.valueOf(cadena.charAt(0)) + (longitud - 2) + String.valueOf(cadena.charAt(longitud - 1)));
            }
        }
    }

}
