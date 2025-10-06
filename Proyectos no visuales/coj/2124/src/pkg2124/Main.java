/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2124;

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
            if (numero % 6 == 0) {
                System.out.println("Y");
            } else {
                System.out.println("N");
            }

        }
    }

}
