/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2733;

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
        boolean bandera;
        for (int i = 0; i < casos; i++) {
            String[] arreglo = entrada.next().split("\\.");
            longitud = arreglo.length;
            bandera = false;
            if (longitud == 4 || longitud == 6) {
                for (int j = 0; j < longitud; j++) {
                    if (!arreglo[j].matches("\\d|\\d\\d|1\\d\\d|2[0-5][0-5]")) {
                        System.out.println("NO");
                        bandera = true;
                        break;
                    }
                }
                if (!bandera) {
                    System.out.println("SI");
                }
            } else {
                System.out.println("NO");
            }
        }
    }

}
