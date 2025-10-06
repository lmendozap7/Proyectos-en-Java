/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2775;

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
            if (palabra.startsWith("a") || palabra.startsWith("e") || palabra.startsWith("i") || palabra.startsWith("o") || palabra.startsWith("u")) {
                System.out.println(palabra + "cow");
            } else {
                System.out.println(palabra.substring(1).concat(String.valueOf(palabra.charAt(0))).concat("ow"));                
            }
        }
    }
    
}
