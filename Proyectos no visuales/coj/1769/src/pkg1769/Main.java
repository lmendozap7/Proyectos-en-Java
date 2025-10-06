/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1769;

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
        String palabra1 = entrada.next();
        String palabra2 = entrada.next();
        if (palabra1.length() > palabra2.length()) {
            for (int i = 0; i < palabra2.length(); i++) {
                if (!palabra1.contains(String.valueOf(palabra2.charAt(i)))) {
                    System.out.println("NO");
                    break;
                }
                if (i == palabra2.length()-1) {
                    System.out.println("YES");
                }
            }
        } else {
            for (int i = 0; i < palabra1.length(); i++) {
                if (!palabra2.contains(String.valueOf(palabra1.charAt(i)))) {
                    System.out.println("NO");
                    break;
                }
                if (i == palabra1.length()-1) {
                    System.out.println("YES");
                }
            }
        }
    }
}
