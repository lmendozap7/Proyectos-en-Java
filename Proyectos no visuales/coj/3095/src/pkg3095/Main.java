/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3095;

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
        int arreglo[] = new int[60];
        arreglo[0] = 0;
        arreglo[1] = 1;
        for (int i = 2; i < 60; i++) {
            arreglo[i] = (arreglo[i - 1] + arreglo[i - 2]) % 10;
        }
        while (entrada.hasNextBigInteger()) {
            System.out.println(arreglo[entrada.nextBigInteger().mod(BigInteger.valueOf(60)).intValue()]);
        }
    }
}
