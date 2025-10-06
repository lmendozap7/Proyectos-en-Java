/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2307;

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
        Map<Character, Integer> mapa = new HashMap<>();
        mapa.put('I', 1);
        mapa.put('V', 5);
        mapa.put('X', 10);
        mapa.put('L', 50);
        mapa.put('C', 100);
        mapa.put('D', 500);
        mapa.put('M', 1000);
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt(), decimal, longitud;
        String romano;
        for (int i = 0; i < casos; i++) {
            romano = entrada.next();
            longitud = romano.length();
            if (longitud == 1) {
                decimal = mapa.get(romano.charAt(0));
            } else {
                decimal = mapa.get(romano.charAt(longitud - 1));
                for (int j = longitud - 2; j >= 0; j--) {
                    if (mapa.get(romano.charAt(j)) < mapa.get(romano.charAt(j + 1))) {
                        decimal -= mapa.get(romano.charAt(j));
                    } else {
                        decimal += mapa.get(romano.charAt(j));
                    }
                }
            }
            if (decimal % 3 == 0) {
                System.out.println("YES " + decimal);
            } else {
                System.out.println("NO " + decimal);
            }
        }
    }

}
