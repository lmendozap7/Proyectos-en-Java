/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2200;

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
        int n, contador;
        while (entrada.hasNextInt()) {
            n = entrada.nextInt()/2 + 1;
            contador = 0;
            for (int m = 2; m < n; m++) {
                if (m % n != 0) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }

}
