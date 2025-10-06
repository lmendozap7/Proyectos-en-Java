/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1482;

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
        int[] arreglo = new int[casos];

        for (int i = 0; i < casos; i++) {
            int difX = 0;
            int difY = 0;
            int x1 = entrada.nextInt();
            int y1 = entrada.nextInt();
            int x2 = entrada.nextInt();
            int y2 = entrada.nextInt();
            for (int j = Math.min(x1, x2); j < Math.max(x1, x2); j++) {
                difX++;
            }
            for (int j = Math.min(y1, y2); j < Math.max(y1, y2); j++) {
                difY++;
            }
            arreglo[i] = difX + difY;
        }
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i]);
        }
    }

}
