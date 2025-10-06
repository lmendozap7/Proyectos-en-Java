/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2633;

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
        double mayor = 0, R, H;
        for (int i = 0; i < casos; i++) {
            switch (entrada.next()) {
                case "C":
                    R = entrada.nextDouble();
                    H = entrada.nextDouble();
                    mayor = Math.max(mayor, volumenCono(R, H));
                    break;
                case "L":
                    R = entrada.nextDouble();
                    H = entrada.nextDouble();
                    mayor = Math.max(mayor, volumenCilindro(R, H));
                    break;
                default:
                    R = entrada.nextDouble();
                    mayor = Math.max(mayor, volumenEsfera(R));
                    break;
            }
        }
        System.out.printf("%.3f%n", mayor);
    }
    static final double PI = 3.14159;

    private static double volumenCono(double R, double H) {
        return (double) volumenCilindro(R, H) / 3;
    }

    private static double volumenCilindro(double R, double H) {
        return PI * Math.pow(R, 2) * H;
    }

    private static double volumenEsfera(double R) {
        return (double) 4 / 3 * PI * Math.pow(R, 3);
    }

}
