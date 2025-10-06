/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1101;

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
            int a = entrada.nextInt();
            int b = entrada.nextInt();
            if (a % 2 != 0) {
                for (int j = a; j <= b; j += 2) {
                    String binario = Integer.toBinaryString(j);
                    if (binario.charAt(0) == binario.charAt(binario.length() - 1)) {
                        StringBuilder reverso = new StringBuilder(binario).reverse();
                        if (binario.equals(reverso.toString())) {
                            System.out.print(j + " ");
                        }
                    }
                }
            } else {
                for (int j = a + 1; j <= b; j += 2) {
                    String binario = Integer.toBinaryString(j);
                    if (binario.charAt(0) == binario.charAt(binario.length() - 1)) {
                        StringBuilder reverso = new StringBuilder(binario).reverse();
                        if (binario.equals(reverso.toString())) {
                            System.out.print(j + " ");
                        }
                    }
                }
            }
            System.out.println();
        }
    }

}
