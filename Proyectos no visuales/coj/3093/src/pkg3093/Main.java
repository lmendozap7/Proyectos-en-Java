/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3093;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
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
        Map<Character, Integer> diccionario = new HashMap<>();
        diccionario.put('A', 1);
        diccionario.put('B', 2);
        diccionario.put('C', 3);
        diccionario.put('D', 4);
        diccionario.put('E', 5);
        diccionario.put('F', 6);
        diccionario.put('G', 7);
        diccionario.put('H', 8);
        diccionario.put('I', 9);
        diccionario.put('J', 10);
        diccionario.put('K', 11);
        diccionario.put('L', 12);
        diccionario.put('M', 13);
        diccionario.put('N', 14);
        diccionario.put('O', 15);
        diccionario.put('P', 16);
        diccionario.put('Q', 17);
        diccionario.put('R', 18);
        diccionario.put('S', 19);
        diccionario.put('T', 20);
        diccionario.put('U', 21);
        diccionario.put('V', 22);
        diccionario.put('W', 23);
        diccionario.put('X', 24);
        diccionario.put('Y', 25);
        diccionario.put('Z', 26);
        BigInteger multiplicacion = BigInteger.ONE;
        char[] arreglo = entrada.next().toCharArray();
        for (int i = 0; i < arreglo.length; i++) {
            multiplicacion = multiplicacion.multiply(BigInteger.valueOf(diccionario.get(arreglo[i])));
        }
        BigInteger resultado = multiplicacion.remainder(BigInteger.valueOf(26));
        if (resultado.compareTo(BigInteger.valueOf(9)) == 1) {
            System.out.println(resultado);
        } else {
            if (resultado.equals(BigInteger.ZERO)) {
                System.out.println("00");
            }
            if (resultado.equals(BigInteger.ONE)) {
                System.out.println("01");
            }
            if (resultado.equals(BigInteger.valueOf(2))) {
                System.out.println("02");
            }
            if (resultado.equals(BigInteger.valueOf(3))) {
                System.out.println("03");
            }
            if (resultado.equals(BigInteger.valueOf(4))) {
                System.out.println("04");
            }
            if (resultado.equals(BigInteger.valueOf(5))) {
                System.out.println("05");
            }
            if (resultado.equals(BigInteger.valueOf(6))) {
                System.out.println("06");
            }
            if (resultado.equals(BigInteger.valueOf(7))) {
                System.out.println("07");
            }
            if (resultado.equals(BigInteger.valueOf(8))) {
                System.out.println("08");
            }
            if (resultado.equals(BigInteger.valueOf(9))) {
                System.out.println("09");
            }

        }
    }

}
