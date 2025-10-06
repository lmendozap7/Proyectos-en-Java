/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1455;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static long mcd(long a, long b) {
        if (b == 0) {
            return a;
        } else {
            return mcd(b, a % b);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero = entrada.nextInt();
        long inicio = entrada.nextLong();
        long fin = entrada.nextLong();
        long suma = 0;
        for (long i = inicio; i <= fin; i++) {
            if (mcd(numero, i) == 1) {
                suma++;
            }
        }
        System.out.println(suma);
    }

}
