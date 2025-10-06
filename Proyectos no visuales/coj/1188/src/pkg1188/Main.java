/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1188;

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
        String primero = entrada.next();
        String segundo = entrada.next();
        int contador = 0;
        for (int i = 0; i < primero.length(); i++) {
            for (int j = 0; j < segundo.length(); j++) {
                contador += Integer.parseInt(String.valueOf(primero.charAt(i))) * Integer.parseInt(String.valueOf(segundo.charAt(j)));
            }
        }
        System.out.println(contador);
    }

}
