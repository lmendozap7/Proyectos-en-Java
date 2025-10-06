/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2196;

import java.math.BigInteger;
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
        int captura = entrada.nextInt();
        String[] arreglo = new String[captura];
        for (int i = 0; i < captura; i++) {
            if (entrada.nextBigInteger().mod(BigInteger.valueOf(2)) == BigInteger.valueOf(0)) {
                arreglo[i] = "even";
            } else {
                arreglo[i] = "odd";
            }
        }
        for (int i = 0; i < captura; i++) {
            System.out.println(arreglo[i]);
        }
    }

}
