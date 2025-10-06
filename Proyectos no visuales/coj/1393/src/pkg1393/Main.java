/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1393;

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
        Scanner in = new Scanner(System.in);

        BigInteger num = in.nextBigInteger();
        String numero = num.pow(in.nextInt()).toString();
        int largo = numero.length();

        if (largo <= 70) {
            System.out.println(numero);
        } else {
            int size = largo / 70, indice = 0;
            for (int i = 0; i < size; i++) {
                System.out.println(numero.substring(indice, indice + 70));
                indice += 70;
            }
            System.out.println(numero.substring(size * 70, largo));
        }

    }

}
