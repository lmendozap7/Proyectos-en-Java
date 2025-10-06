/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2805;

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
        int longitud = entrada.nextInt(), asterisco = 0, noAsterisco = 0;
        String linea = entrada.next();
        StringBuilder completo = new StringBuilder();
        completo.append("*");
        for (int i = 0; i < longitud; i++) {
            if (linea.charAt(i) == 'S') {
                completo.append("*");
            } else {
                completo.append("*");
                i++;
            }
        }
        if (longitud < completo.length()) {
            System.out.println(longitud);
        } else {
            System.out.println(completo.length());
        }
    }

}
