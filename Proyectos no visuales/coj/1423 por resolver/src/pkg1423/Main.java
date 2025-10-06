/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1423;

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
        double numero;
        while (entrada.hasNext()) {
            numero = entrada.nextDouble();
            System.out.printf("%.6f\n", Math.sqrt(Math.pow(numero / 2, 2) - Math.pow(numero / 4, 2)));
        }
    }
}
