/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1297;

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
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            BigInteger numero = entrada.nextBigInteger();
            if (numero.mod(BigInteger.valueOf(495)).equals(BigInteger.valueOf(0))) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
