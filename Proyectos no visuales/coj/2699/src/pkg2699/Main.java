/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2699;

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
        int suma = 0;
        for (int i = 0; i < 30; i++) {
            suma += entrada.nextInt();
        }
        System.out.printf("%.3f\n", (double) suma / 30 + suma);
    }

}
