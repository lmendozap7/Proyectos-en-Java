/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2625;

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
        int lineas = entrada.nextInt();
        int caracteres = entrada.nextInt();
        StringBuilder cadena = new StringBuilder();
        String oie = "OIE";
        for (int i = 0; i < lineas; i++) {
            for (int j = 0; j < caracteres; j++) {
                System.out.print(oie.charAt((i + j) % 3));

            }
            System.out.println();
        }
    }

}
