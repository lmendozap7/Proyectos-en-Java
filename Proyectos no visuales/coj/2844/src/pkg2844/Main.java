/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2844;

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
        String palabra = entrada.nextLine();
        int contador = 0;
        while (entrada.hasNextLine()) {
            String cadena = entrada.nextLine();
            if (cadena.contains(palabra)) {
                for (int i = 0; i <= cadena.length() - palabra.length(); i++) {
                    String temporal = cadena.substring(i, i + palabra.length());
                    if (temporal.equals(palabra)) {
                        contador++;
                    }
                }
            }

        }
        System.out.println(contador);
    }

}
