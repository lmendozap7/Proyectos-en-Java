/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2427;

import java.util.Scanner;

/**
 *
 * @author Carmen
 */
public class Main {

    static final int cantMax = 1000100;
    static int numPrimos, primos[] = new int[cantMax];
    static boolean esPrimo[] = new boolean[cantMax];

    static void criba() {
        for (int i = 2, j; i < cantMax; i++) {
            if (!esPrimo[i]) {
                primos[numPrimos++] = i;
                for (j = i + i; j < cantMax; j += i) {
                    esPrimo[j] = true;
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
        int a, b, contador = 0, inicio, fin;
        while (true) {
            a = entrada.nextInt();
            b = entrada.nextInt();
            if (a == 0 && b == 0) {
                break;
            }
            inicio = Math.min(a, b);
            fin = Math.max(a, b);
            for (int i = a; i <= b; i++) {
                if (!esPrimo[i]) {
                    contador++;
                }
            }
            System.out.println(contador);
            contador = 0;
        }
    }

}
