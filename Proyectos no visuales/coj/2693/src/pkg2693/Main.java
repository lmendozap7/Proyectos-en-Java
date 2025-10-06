/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2693;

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
        String probabilidad = entrada.next();
        double salida = Double.parseDouble(probabilidad);
        int lugares = entrada.nextInt();
        if (lugares == 1) {
            System.out.println((double) Math.round(salida * 10) / 10);
        }
        if (lugares == 2) {
            System.out.println((double) Math.round(salida * 100) / 100);
        }
        if (lugares == 3) {
            System.out.println((double) Math.round(salida * 1000) / 1000);
        }
        if (lugares == 4) {
            System.out.println((double) Math.round(salida * 10000) / 10000);
        }
        if (lugares == 5) {
            System.out.println((double) Math.round(salida * 100000) / 100000);
        }
        if (lugares == 6) {
            System.out.println((double) Math.round(salida * 1000000) / 1000000);
        }

    }

}
