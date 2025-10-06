/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2849;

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
        BigInteger p = BigInteger.ONE;
        int contador = 0;
        while (true) {
            int numero = entrada.nextInt();
            if (numero == 0) {
                break;
            }
            for (int i = 1; i <= numero; i++) {
                if (numero % i == 0) {
                    p = p.multiply(BigInteger.valueOf(i));
                }
            }
            for (BigInteger i = BigInteger.ONE; i.compareTo(p) <= 0; i = i.add(BigInteger.ONE)) {
                if (p.remainder(i).equals(BigInteger.ZERO)) {
                    contador++;
                }
            }
            System.out.println(contador);
            contador = 0;
            p = BigInteger.ONE;
        }
    }
}
