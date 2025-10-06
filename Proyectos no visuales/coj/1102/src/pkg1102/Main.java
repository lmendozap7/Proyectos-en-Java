/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1102;

import java.math.BigInteger;
import java.util.Scanner;
import java.util.ArrayList;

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
        ArrayList arreglo = new ArrayList();
        
        while (true) {
            BigInteger numero = entrada.nextBigInteger();
            if (numero.equals(BigInteger.valueOf(0))) {
                break;
            }
            if (numero.mod(BigInteger.valueOf(11)) == BigInteger.valueOf(0)) {
                arreglo.add(numero + " is a multiple of 11.");
            } else {
                arreglo.add(numero + " is not a multiple of 11.");
            }
        }
        for (Object arreglo1 : arreglo) {
            System.out.println(arreglo1);
        }
    }
}
