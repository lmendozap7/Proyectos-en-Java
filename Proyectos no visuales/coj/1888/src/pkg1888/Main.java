/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1888;

import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    public static boolean sumaDigsMult6(String cadena) {
        int sumatoria = 0;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) != '-') {
                sumatoria += Integer.parseInt(String.valueOf(cadena.charAt(i)));
            }

        }
        if (sumatoria % 6 == 0) {
            return true;
        }
        return false;

    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        while (entrada.hasNext()) {
            String cadena = entrada.next();
            BigInteger numero = new BigInteger(cadena);
            if (cadena.contains("6") && numero.remainder(BigInteger.valueOf(6)).equals(BigInteger.ZERO) && sumaDigsMult6(cadena)) {
                System.out.println("EVIL");
            } else {
                System.out.println("GOOD");
            }
        }
    }

}
