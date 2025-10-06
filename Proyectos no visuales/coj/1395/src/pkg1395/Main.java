/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1395;

import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static BigInteger factorial(BigInteger numero) {
        if (numero.equals(BigInteger.valueOf(0))) {
            return BigInteger.valueOf(1);
        } else {
            return (factorial(numero.subtract(BigInteger.valueOf(1)))).multiply(numero);

        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        int[] arreglo = new int[casos];
        for (int i = 0; i < casos; i++) {
            BigInteger numero = entrada.nextBigInteger();
            if (numero.intValue() >= 1 && numero.intValue() <= 10000000) {
                BigInteger factorialNum = factorial(numero);
                String cadena = String.valueOf(factorialNum);
                arreglo[i] = cadena.length();
            }

        }
        for (int i = 0; i < casos; i++) {
            System.out.println(arreglo[i]);
        }
    }
}
