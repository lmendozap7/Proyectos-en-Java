/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3148;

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
            String casilla = entrada.next();
            if (casilla.charAt(0) == 'a' || casilla.charAt(0) == 'c' || casilla.charAt(0) == 'e' || casilla.charAt(0) == 'g') {
                if ((int) casilla.charAt(1) % 2 == 0) {
                    System.out.println("BLACK");
                } else {
                    System.out.println("WHITE");
                }
            } else {
                if ((int) casilla.charAt(1) % 2 == 0) {
                    System.out.println("WHITE");
                } else {
                    System.out.println("BLACK");
                }
            }
        }
    }

}
