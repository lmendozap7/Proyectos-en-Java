/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2315;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static long sumaDigitos(long numero) {
        long suma;
        String numCadena;
        int longitud;
        numCadena = String.valueOf(numero);
        longitud = numCadena.length();
        suma = 0;
        for (int i = 0; i < longitud; i++) {
            suma += Long.valueOf(String.valueOf(numCadena.charAt(i)));
        }
        return suma;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        long numero, contador, sumaOriginal;
        while (true) {
            numero = entrada.nextLong();
            if (numero == 0) {
                break;
            }
            contador = 11;
            sumaOriginal = sumaDigitos(numero);
            while (sumaOriginal != sumaDigitos(numero * contador)) {
                contador++;
            }
            System.out.println(contador);
        }
    }

}
