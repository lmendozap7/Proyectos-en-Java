/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2281;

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
        int casos = entrada.nextInt(), longitud;
        String palabra;
        for (int i = 0; i < casos; i++) {
            palabra = entrada.next();
            longitud = (int) Math.sqrt(palabra.length());
            for (int j = longitud - 1; j >= 0; j--) {
                for (int k = j; k < palabra.length(); k += longitud) {
                    System.out.print(palabra.charAt(k));
                }
            }
            System.out.println("");
        }
    }

}
