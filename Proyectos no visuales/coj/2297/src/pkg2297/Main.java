/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2297;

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
        int suma = 0;
        for (int i = 0; i < casos; i++) {

            String cadena = entrada.next();
            if (!cadena.contains("CD")) {
                suma++;
            }

        }
        System.out.println(suma);
    }

}
