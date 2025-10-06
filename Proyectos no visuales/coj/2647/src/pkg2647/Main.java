/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2647;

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
        int paraDividir = entrada.nextInt();
        int cantidad;
        BigInteger sumatoria;
        for (int i = 0; i < casos; i++) {
            cantidad = entrada.nextInt() * 2;
            sumatoria = new BigInteger("0");
            for (int j = 1; j < cantidad; j += 2) {
                sumatoria = sumatoria.add(BigInteger.valueOf(j));
            }
            System.out.println(sumatoria.remainder(BigInteger.valueOf(paraDividir)));
        }
    }
}
