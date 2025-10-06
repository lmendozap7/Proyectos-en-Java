/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2150;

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
            String palabra = entrada.next();
            String mitad1, mitad2;
            if (palabra.length() % 2 == 0) {
                mitad1 = palabra.substring(0, palabra.length() / 2);
                mitad2 = palabra.substring(palabra.length() / 2);
            } else {
                mitad1 = palabra.substring(0, palabra.length() / 2 + 1);
                mitad2 = palabra.substring(palabra.length() / 2);
            }
            int mayus1 = 0;
            int minus1 = 0;
            int mayus2 = 0;
            int minus2 = 0;
            for (int j = 0; j < mitad1.length(); j++) {
                if (Character.isUpperCase(mitad1.charAt(j))) {
                    mayus1++;
                } else {
                    minus1++;
                }
            }

            for (int j = 0; j < mitad2.length(); j++) {
                if (Character.isUpperCase(mitad2.charAt(j))) {
                    mayus2++;
                } else {
                    minus2++;
                }
            }
            if (mayus1 == mayus2 && minus1 == minus2) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
        }
    }

}
