/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2925;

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
        int a, b, cantidad = 0;
        for (int i = 0; i < casos; i++) {
            a = entrada.nextInt();
            b = entrada.nextInt();
            if (a == b) {
                System.out.println(cantidad);
            } else {
                while (a != b) {
                    if (a > b) {
                        a /= 2;
                        cantidad++;
                    }
                    if (a < b) {
                        a++;
                        cantidad++;
                    }
                }
            }
            System.out.println(cantidad);
            cantidad = 0;
        }
    }

}
