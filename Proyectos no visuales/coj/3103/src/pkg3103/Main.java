/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3103;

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
        int casos = entrada.nextInt(), cantidad, sumatoria = 0;
        double numero;
        for (int i = 0; i < casos; i++) {
            cantidad = entrada.nextInt();
            for (int j = 0; j < cantidad; j++) {
                numero = Math.sqrt(Math.pow(entrada.nextInt(), 2) + Math.pow(entrada.nextInt(), 2));
                if (numero >= 0 && numero <= 20) {
                    sumatoria += 10;
                    continue;
                }
                if (numero > 20 && numero <= 40) {
                    sumatoria += 9;
                    continue;
                }
                if (numero > 40 && numero <= 60) {
                    sumatoria += 8;
                    continue;
                }
                if (numero > 60 && numero <= 80) {
                    sumatoria += 7;
                    continue;
                }
                if (numero > 80 && numero <= 100) {
                    sumatoria += 6;
                    continue;
                }
                if (numero > 100 && numero <= 120) {
                    sumatoria += 5;
                    continue;
                }
                if (numero > 120 && numero <= 140) {
                    sumatoria += 4;
                    continue;
                }
                if (numero > 140 && numero <= 160) {
                    sumatoria += 3;
                    continue;
                }
                if (numero > 160 && numero <= 180) {
                    sumatoria += 2;
                    continue;
                }
                if (numero > 180 && numero <= 200) {
                    sumatoria += 1;
                }
            }
            System.out.println(sumatoria);
            sumatoria = 0;
        }
    }

}
