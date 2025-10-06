/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2420;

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
            String cadena = Integer.toBinaryString(entrada.nextInt());
            StringBuilder reverso = new StringBuilder(cadena).reverse();
            if (cadena.equals(reverso.toString())) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

}
