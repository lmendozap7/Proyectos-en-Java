/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3239;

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
        int longitud;
        String palabra;
        boolean bandera = false;
        for (int i = 0; i < casos; i++) {
            longitud = entrada.nextInt();
            palabra = entrada.next();
            for (int j = 0; j < longitud - 1; j++) {
                for (int k = j + 1; k < longitud; k++) {
                    if (palabra.charAt(k) > palabra.charAt(j)) {
                        bandera = true;
                        System.out.print(k + 1 + " ");
                        break;
                    }
                }
                if (!bandera) {
                    System.out.print("-1 ");
                }
                bandera=false;
            }
            System.out.println("-1");
        }
    }
}
