/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package criba;

/**
 *
 * @author luism
 */
public class Criba {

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
        // TODO code application logic here
    }

}
