/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2272;

import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        BigInteger numero;
        int casos = entrada.nextInt();
        while (casos-- > 0) {
            numero = entrada.nextBigInteger();
            if (numero.equals(BigInteger.ZERO)) {
                System.out.println(2);
            } else {
                numero = numero.subtract(BigInteger.ONE);
                System.out.println(numero.nextProbablePrime());
            }
        }
    }
}
