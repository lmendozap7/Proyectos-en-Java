/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2175;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static final int cantMax = 1000006;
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
        Scanner entrada = new Scanner(System.in);
        criba();
        int casos = entrada.nextInt();
        int numero;
        for (int i = 0; i < casos; i++) {
            numero = entrada.nextInt();
            for (int j = 0; j < primos.length; j++) {
                if (primos[j] == numero) {
                    System.out.println(numero + " " + numero);
                    break;
                }
                if (primos[j] > numero) {
                    System.out.println(primos[j - 1] + " " + primos[j]);
                    break;
                }
            }
        }
    }
}
