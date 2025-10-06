/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2568;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static double distancia(double x1, double x2, double y1, double y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cantidad = entrada.nextInt();
        double Xs[] = new double[cantidad];
        double Ys[] = new double[cantidad];
        for (int i = 0; i < cantidad; i++) {
            Xs[i] = entrada.nextDouble();
            Ys[i] = entrada.nextDouble();
        }
        double mayor = Double.MIN_VALUE;
        for (int i = 0; i < cantidad; i++) {
            for (int j = 0; j < cantidad; j++) {
                if (i != j) {
                    mayor = Math.max(mayor, distancia(Xs[i], Xs[j], Ys[i], Ys[j]));
                }
            }
        }
        System.out.printf("%.4f\n", mayor);
    }

}
