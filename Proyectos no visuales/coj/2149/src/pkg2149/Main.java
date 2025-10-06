/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2149;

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
            int mayus = 0;
            int minus = 0;
            String cadena = entrada.next();
            for (int j = 0; j < cadena.length(); j++) {
                if (Character.isUpperCase(cadena.charAt(j))) {
                    mayus++;
                } else {
                    minus++;
                }
            }
            if (mayus == minus) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
        }
    }

}
