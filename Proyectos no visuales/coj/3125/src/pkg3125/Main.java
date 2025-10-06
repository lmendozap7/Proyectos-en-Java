/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3125;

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
        Map<String, Integer> diccionario = new HashMap<>();
        diccionario.put("000", 0);
        diccionario.put("001", 1);
        diccionario.put("010", 2);
        diccionario.put("011", 3);
        diccionario.put("100", 4);
        diccionario.put("101", 5);
        diccionario.put("110", 6);
        diccionario.put("111", 7);
        StringBuilder cadena = new StringBuilder(entrada.next());
        while (cadena.length() % 3 != 0) {
            cadena.insert(0, '0');
        }
        StringBuilder salida = new StringBuilder();
        for (int i = 0; i < cadena.length(); i += 3) {
            salida.append(diccionario.get(cadena.substring(i, i + 3)));
        }
        System.out.println(salida.toString());
    }

}
