/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2205;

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
        int casos = entrada.nextInt(), contador, longitud;
        String cadena;
        for (int i = 0; i < casos; i++) {
            contador = 0;
            int a = entrada.nextInt();
            int b = entrada.nextInt();
            for (int j = a; j <= b; j++) {
                cadena = Integer.toBinaryString(j);
                longitud = cadena.length();
                for (int k = 0; k < longitud; k++) {
                    if (cadena.charAt(k) == '1') {
                        contador++;
                    }
                }
            }
            System.out.println(contador);
        }
    }
}
