/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1418;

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
        String vocales = "aeiouAEIOU";
        StringBuilder palabra, resultado;
        int temporal;
        char consonante;
        while (entrada.hasNextLine()) {
            palabra = new StringBuilder(entrada.nextLine());
            resultado = new StringBuilder();
            for (int i = 0; i < palabra.length();) {
                temporal = i;
                if (Character.isLetter(palabra.charAt(i))) {
                    if (vocales.contains(String.valueOf(palabra.charAt(i)))) {
                        while (++temporal < palabra.length() && Character.isLetter(palabra.charAt(temporal))) {
                        }
                        if (temporal < palabra.length()) {
                            resultado = resultado.append(palabra, i, temporal).append("ay").append(palabra.charAt(temporal));
                        } else {
                            resultado = resultado.append(palabra, i, temporal).append("ay");
                        }
                        i = temporal + 1;
                    } else {
                        consonante = palabra.charAt(i);
                        while (++temporal < palabra.length() && Character.isLetter(palabra.charAt(temporal))) {
                        }
                        if (temporal < palabra.length()) {
                            resultado = resultado.append(palabra, i + 1, temporal).append(consonante).append("ay").append(palabra.charAt(temporal));
                        } else {
                            resultado = resultado.append(palabra, i + 1, temporal).append(consonante).append("ay");
                        }
                        i = temporal + 1;
                    }
                } else {
                    resultado = resultado.append(palabra.charAt(i));
                    i++;
                }
            }
            System.out.println(resultado);
        }
    }
}
