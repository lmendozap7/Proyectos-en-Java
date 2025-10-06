/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1573;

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
            long numero = Long.parseLong(entrada.next(), 16);
            BigInteger acumulado = (BigInteger.valueOf(numero).multiply(BigInteger.valueOf(numero + 1)).divide(BigInteger.valueOf(2)));
            if (acumulado.remainder(BigInteger.valueOf(numero)).equals(BigInteger.ZERO)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

}
