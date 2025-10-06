/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2425;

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
        int casos, exponente, guardarExp = 0;
        String base, guardarBase = "";
        BigInteger calculo, mayor;
        while (true) {
            casos = entrada.nextInt();
            if (casos == 0) {
                break;
            }
            mayor = BigInteger.ZERO;
            for (int i = 0; i < casos; i++) {
                base = entrada.next();
                exponente = entrada.nextInt();
                calculo = new BigInteger(base).pow(exponente);
                if (calculo.compareTo(mayor) > 0) {
                    mayor = calculo;
                    guardarBase = base;
                    guardarExp = exponente;
                }

            }
            System.out.println(guardarBase + " " + guardarExp);
        }

    }

}
