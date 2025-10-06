/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2853;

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
        int lado;
        while (true) {
            lado = entrada.nextInt();
            if (lado == 0) {
                break;
            }
            System.out.printf("%.3f%n", 2 * Math.pow(0.414106767419299 * lado, 2) * (1 + Math.sqrt(2)));
        }
    }
}
