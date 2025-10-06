/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2608;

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
        BigInteger a = entrada.nextBigInteger();
        BigInteger b = entrada.nextBigInteger();
        String cadena = "";
        for (BigInteger i = a; i.compareTo(b) <= 0; i = i.add(BigInteger.ONE)) {
            cadena = cadena.concat(i.toString(2).replace("0", ""));
        }
        System.out.println(cadena.length());
    }

}
