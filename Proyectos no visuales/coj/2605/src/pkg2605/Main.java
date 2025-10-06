/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2605;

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
        Map<Integer, Integer> diccionario = new HashMap<>();
        diccionario.put(1, 1);
        diccionario.put(2, 7);
        diccionario.put(3, 2);
        diccionario.put(4, 3);
        int numero = entrada.nextInt();
        System.out.println(diccionario.get(numero));
    }
    
}
