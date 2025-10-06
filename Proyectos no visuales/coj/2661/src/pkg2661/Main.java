/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2661;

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
        BigInteger exponente;
        BigInteger numero7 = BigInteger.valueOf(7);
        BigInteger numero9 = BigInteger.valueOf(9);
        while (entrada.hasNextBigInteger()) {
            exponente = entrada.nextBigInteger();
            System.out.println(numero7.modPow(exponente, numero9));
        }
    }

}
