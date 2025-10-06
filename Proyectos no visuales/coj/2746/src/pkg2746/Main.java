/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2746;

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
        String palabra = entrada.readLine(), vocales = "AEIOU";
        int contarVocales = 0;
        for (int i = 0; i < palabra.length(); i++) {
            if (vocales.contains(String.valueOf(palabra.charAt(i)))) {
                contarVocales++;
            }
        }
        System.out.println(contarVocales + " " + (palabra.length() - contarVocales));
    }

}
