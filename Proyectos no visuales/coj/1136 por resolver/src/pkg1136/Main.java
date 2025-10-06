/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1136;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static boolean esPrimo(int x) {
        if (x <= 1) {
            return false;
        }
        if (x <= 3) {
            return true;
        }
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            int m = entrada.nextInt();
            int n = entrada.nextInt();
            for (int j = m; j <= n; j++) {
                if (esPrimo(j)) {
                    System.out.println(j);
                }
            }
            System.out.println();

        }
    }
}
