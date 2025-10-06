/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1862;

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
        while (entrada.hasNextLong()) {
            long a = entrada.nextLong();
            long b = entrada.nextLong();
            long c = entrada.nextLong();
            long d = entrada.nextLong();
            long e = entrada.nextLong();
            long f = entrada.nextLong();
            for (long x = 0; x < f; x++) {
                if (a * x * x * x * x + b * x * x * x + c * x * x + d * x + e > f) {
                    System.out.println(-1);
                    break;
                } else if (a * x * x * x * x + b * x * x * x + c * x * x + d * x + e == f) {
                    System.out.println(x);
                    break;
                }
            }
        }
    }
}
