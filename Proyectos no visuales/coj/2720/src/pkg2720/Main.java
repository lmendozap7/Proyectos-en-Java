/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2720;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static final int cantMax = 10000;
    static int numPrimos, primos[] = new int[cantMax], esPrimo[] = new int[cantMax];

    static void criba() {
        for (int i = 2, j; i < cantMax; i++) {
            if (esPrimo[i] == 0) {
                primos[numPrimos++] = i;
                for (j = i + i; j < cantMax; j += i) {
                    esPrimo[j] = 1;
                }
            }
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        criba();
        Scanner entrada = new Scanner(System.in);
        int numero = entrada.nextInt();
        int cantidad = entrada.nextInt();
        for (int i = 0; i < cantMax; i++) {
            if (primos[i] + primos[i + 1] + 1 > numero) {
                break;
            }

            if (esPrimo[primos[i] + primos[i + 1] + 1] == 0) {
                cantidad--;
            }
        }
        System.out.println((cantidad <= 0) ? "YES" : "NO");
    }
}
