/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2736;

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
        String cadena = entrada.next();
        System.out.println(cadena);
        int contador;
        while (cadena.contains("1")) {
            contador = 0;
            for (int i = 0; i < cadena.length(); i++) {
                if (cadena.charAt(i) == '1') {
                    contador++;
                }
            }
            if (contador == 1) {
                break;
            } else {
                cadena = Integer.toBinaryString(contador);
                System.out.println(cadena);
            }
        }
    }
}
