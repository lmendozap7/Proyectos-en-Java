/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2363;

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
        StringBuilder numero = new StringBuilder(entrada.next());
        boolean bandera = false;
        for (int i = numero.length() - 1; i > 0; i--) {
            char primero = numero.charAt(i);
            char segundo = numero.charAt(i - 1);
            if (primero > segundo) {
                numero.replace(i, i + 1, String.valueOf(segundo));
                numero.replace(i - 1, i, String.valueOf(primero));
                bandera = true;
                break;
            }
        }
        if (bandera) {
            System.out.println(numero);
        } else {
            System.out.println(0);
        }

    }

}
