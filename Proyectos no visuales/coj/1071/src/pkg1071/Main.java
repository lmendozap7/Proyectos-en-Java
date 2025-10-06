/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1071;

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
        while (entrada.hasNextBigInteger()) {
            BigInteger numero = entrada.nextBigInteger();
            if (numero.equals(BigInteger.ONE)) {
                System.out.println(1);
            } else {
                System.out.println(numero.multiply(BigInteger.valueOf(2)).subtract(BigInteger.valueOf(2)));
            }
        }
    }

}
