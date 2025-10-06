/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2623;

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
        String palabra = entrada.next();
        StringBuilder mitad1, mitad2;
        int longitud = palabra.length();
        if (longitud == 1) {
            System.out.println(palabra);
        } else {
            if (longitud % 2 == 0) {
                mitad1 = new StringBuilder(palabra.substring(0, longitud / 2)).reverse();
                mitad2 = new StringBuilder(palabra.substring(longitud / 2)).reverse();
                System.out.println(mitad1.append(mitad2));
            } else {
                mitad1 = new StringBuilder(palabra.substring(0, longitud / 2)).reverse().append(palabra.charAt(longitud / 2));
                mitad2 = new StringBuilder(palabra.substring(longitud / 2 + 1)).reverse();
                System.out.println(mitad1.append(mitad2));
            }
        }
    }
}
