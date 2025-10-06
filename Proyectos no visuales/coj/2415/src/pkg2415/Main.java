/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2415;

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
        int pisos;
        double total = 0;
        for (int i = 0; i < casos; i++) {
            pisos = entrada.nextInt();
            for (int j = 0; j < pisos; j++) {
                total += Math.PI * Math.pow(entrada.nextInt(), 2) * entrada.nextInt();
            }
            System.out.printf("%.2f\n", total);
            total=0;
        }
    }

}
