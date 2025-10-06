/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1493;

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
        String forma = entrada.next();
        if (forma.equals("circle")) {
            double radio = entrada.nextDouble();
            double areaCirculo = (3.14 * Math.pow(radio, 2));
            System.out.printf("%.2f\n", areaCirculo);
        } else {
            double base = entrada.nextDouble();
            double altura = entrada.nextDouble();
            double areaTriangulo = base * altura / 2;
            System.out.printf("%.2f\n", areaTriangulo);
        }

    }
}
