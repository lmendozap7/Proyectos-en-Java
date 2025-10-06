/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1268;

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
        BigInteger numero = BigInteger.ONE;
        int factorial = entrada.nextInt();
        for (int i = 2; i <= factorial; i++) {
            numero = numero.multiply(BigInteger.valueOf(i));
        }
        if (numero.remainder(BigInteger.valueOf(factorial).pow(2)).equals(BigInteger.ZERO)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

}
