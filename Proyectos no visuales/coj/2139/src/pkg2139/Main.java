/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2139;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static String crearPatron(String cadena) {
        StringBuilder patron = new StringBuilder();
        int longitud = cadena.length();
        for (int i = 0; i < longitud; i++) {
            patron.append(".*").append(cadena.charAt(i));
        }
        patron.append(".*");
        return patron.toString();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String primera, segunda;
        while (entrada.hasNext()) {
            primera = entrada.next();
            segunda = entrada.next();
            if (segunda.matches(crearPatron(primera))) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}
