/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2979;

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
            int cantidad = entrada.nextInt();
            int suma = 0;
            for (int j = 1; j <= cantidad; j++) {
                if (j != entrada.nextInt()) {
                    suma++;
                }
            }
            System.out.println(suma);
        }
    }

}
