/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3164;

import java.math.BigInteger;
import java.util.Arrays;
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
        int cantidad = entrada.nextInt();
        BigInteger[] Xs = new BigInteger[cantidad];
        BigInteger[] Ys = new BigInteger[cantidad];
        for (int i = 0; i < cantidad; i++) {
            Xs[i] = entrada.nextBigInteger();
            Ys[i] = entrada.nextBigInteger();
        }
        Arrays.sort(Xs);
        Arrays.sort(Ys);
        BigInteger distMayX = Xs[Xs.length - 1].subtract(Xs[0]);
        BigInteger distMayY = Ys[Ys.length - 1].subtract(Ys[0]);
        if (distMayX.compareTo(distMayY) > 0) {
            System.out.println(distMayX.pow(2));
        } else {
            System.out.println(distMayY.pow(2));
        }
    }
    
}
