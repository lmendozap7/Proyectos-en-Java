/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1774;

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
        String palabra = entrada.nextLine();
        if (palabra.equals(palabra.toLowerCase()) || (Character.isUpperCase(palabra.charAt(0)) && palabra.substring(1).equals(palabra.substring(1).toLowerCase()))) {
            System.out.println(palabra);
        } else {
            for (int i = 0; i < palabra.length(); i++) {
                if (Character.isLowerCase(palabra.charAt(i))) {
                    System.out.print(Character.toUpperCase(palabra.charAt(i)));
                } else {
                    System.out.print(Character.toLowerCase(palabra.charAt(i)));
                }
            }
        }
    }
}
