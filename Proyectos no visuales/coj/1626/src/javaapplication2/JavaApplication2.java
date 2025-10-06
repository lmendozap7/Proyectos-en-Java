/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication2;

import java.util.Scanner;

/**
 *
 * @author Jose Luis
 */
public class JavaApplication2 {

    static int invertir(String cadena) {
        String resultado = "";
        for (int i = cadena.length() - 1; i >= 0; i--) {
            resultado = resultado.concat(String.valueOf(cadena.charAt(i)));
        }
        return Integer.parseInt(resultado);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            int primero = invertir(entrada.next());
            int segundo = invertir(entrada.next());
            System.out.println(invertir(String.valueOf(primero + segundo)));
        }

    }
}
