/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2061;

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
        BigInteger sumatoria, divisor = BigInteger.valueOf(1000000007);
        for (int i = 0; i < casos; i++) {
            int x = entrada.nextInt();
            int n = entrada.nextInt();
            sumatoria = BigInteger.ONE;
            for (int j = 1; j <= n; j++) {
                sumatoria = sumatoria.add(BigInteger.valueOf(x).modPow(BigInteger.valueOf(j), divisor));
            }
            System.out.println(sumatoria.remainder(divisor));
        }
    }

}
