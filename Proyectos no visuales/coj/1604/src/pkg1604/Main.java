/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1604;

import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int mayorDigito(String cadena) {
        char caracter = '0';
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) > caracter) {
                caracter = cadena.charAt(i);
            }
        }
        return Integer.valueOf(String.valueOf(caracter)) + 1;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        BigInteger menor, nuevo;
        String numero;
        for (int i = 0; i < casos; i++) {
            numero = entrada.next();
            menor = new BigInteger(numero);
            for (int j = mayorDigito(numero); j < 11; j++) {
                nuevo = new BigInteger(numero, j);
                if (menor.compareTo(nuevo) > 0) {
                    menor = nuevo;
                }
            }
            if (menor.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) < 0) {
                System.out.println(menor);
            } else {
                System.out.println("-1");
            }
        }
    }

}
