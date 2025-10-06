/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2570;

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

        while (entrada.hasNextInt()) {
            int numero = entrada.nextInt();
            StringBuilder reverso = new StringBuilder(String.valueOf(numero)).reverse();
            if (numero < Integer.valueOf(reverso.toString())) {
                System.out.println("YES");
            } else {
                System.out.println("NO");   
            }
        }
    }

}
