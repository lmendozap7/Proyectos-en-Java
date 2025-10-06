/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3024;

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
        String teclado = "`1234567890-=QWERTYUIOP[]\\ASDFGHJKL;'ZXCVBNM,./";
        while (entrada.hasNextLine()) {
            String texto = entrada.nextLine();
            StringBuilder salida = new StringBuilder();
            for (int i = 0; i < texto.length(); i++) {
                if (texto.charAt(i) == ' ') {
                    salida.append(' ');
                } else {
                    salida.append(teclado.charAt(teclado.indexOf(texto.charAt(i)) - 1));
                }
            }
            System.out.println(salida.toString());

        }

    }

}
