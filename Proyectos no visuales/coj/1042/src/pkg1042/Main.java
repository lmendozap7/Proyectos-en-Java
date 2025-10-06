/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1042;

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
        double promedio = 0;
        for (int i = 0; i < casos; i++) {
            double hipotenusa = entrada.nextDouble();
            double cateto = entrada.nextDouble();
            double cateto2 = (hipotenusa * hipotenusa - cateto * cateto) / (2 * hipotenusa);
            promedio += cateto2;
            System.out.printf("%.1f\n", cateto2);
        }
        System.out.printf("%.1f\n", promedio / casos);
    }
}
