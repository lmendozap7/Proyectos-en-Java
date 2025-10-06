/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1462;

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
        int num = entrada.nextInt();
        BigInteger entero = BigInteger.valueOf(0);
        for (int i = 0; i < num; i++) {
            entero = entero.add(entrada.nextBigInteger().mod(BigInteger.valueOf(128)));
        }
        System.out.println(entero.mod(BigInteger.valueOf(128)));
    }
}