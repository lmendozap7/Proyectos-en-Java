/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3058;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        String cadena = entrada.readLine();
        int contador = 0;
        int longitud = cadena.length();
        for (int i = 0; i < longitud; i++) {
            for (int j = i + 1; j <= longitud; j++) {
                try {
                    if (Integer.parseInt(cadena.substring(i, j)) % 3 == 0) {
                        contador++;
                    }
                } catch (NumberFormatException numberFormatException) {

                }
            }
        }
        System.out.println(contador);
    }

}
