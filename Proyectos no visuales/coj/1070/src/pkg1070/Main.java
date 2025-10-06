/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1070;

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
            int numCuadrados = 0;
            int numRectangulos = 0;
            for (int i = 1; i <= numero; i++) {
                numCuadrados += Math.pow(i, 2);
                numRectangulos += Math.pow(i, 3);

            }
            System.out.println(numCuadrados + " " + numRectangulos);
        }
    }
}
