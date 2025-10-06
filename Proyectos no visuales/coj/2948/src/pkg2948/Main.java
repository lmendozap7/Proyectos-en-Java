/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2948;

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
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            String cadena = entrada.next();
            while (cadena.length() > 1) {
                int contador = 0;
                for (int j = 0; j < cadena.length(); j++) {
                    contador += Integer.parseInt(String.valueOf(cadena.charAt(j)));
                }
                cadena = String.valueOf(contador);
            }
            System.out.println(cadena);
        }
    }

}
