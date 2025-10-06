/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1198;

import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author luism
 */
public class Main {

    static final int cantMax = 1299909;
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
//        System.out.println(numPrimos);
        int numero;
        while (true) {
            numero = entrada.nextInt();
            if (numero == 0) {
                break;
            }
            for (int i = 0; i < cantMax; i++) {
                if (primos[i] < numero) {
                    continue;
                }
                if (primos[i] == numero) {
                    System.out.println("0");
                    break;
                }
                if (primos[i] > numero) {
                    System.out.println(primos[i] - primos[i - 1]);
                    break;
                }
            }

        }
    }

}
