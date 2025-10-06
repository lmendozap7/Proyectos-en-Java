/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3216;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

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
        String completa;
        int longitud, contador = 0;
        Set<Character> conjunto;
        long inicio = entrada.nextLong();
        long fin = entrada.nextLong();
        for (long i = inicio; i <= fin; i++) {
            conjunto = new HashSet<>();
            completa = String.valueOf(i);
            longitud = completa.length();
            for (int j = 0; j < longitud; j++) {
                conjunto.add(completa.charAt(j));
            }
            if (longitud % 2 == 0) {
                if (conjunto.size() <= longitud / 2) {
                    contador++;
                }
            } else {
                if (conjunto.size() <= longitud / 2 + 1) {
                    contador++;
                }
            }
        }
        System.out.println(contador);
    }

}
