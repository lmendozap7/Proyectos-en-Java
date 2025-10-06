/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1177;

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
        while (true) {
            int grupos = entrada.nextInt();
            if (grupos == 0) {
                break;
            }
            StringBuilder palabra = new StringBuilder(entrada.next());
            grupos = palabra.length() / grupos;
            StringBuilder salida = new StringBuilder();
            while (!palabra.toString().isEmpty()) {
                StringBuilder virar = new StringBuilder(palabra.substring(0, grupos)).reverse();
                salida.append(virar);
                palabra.delete(0, grupos);
            }
            System.out.println(salida);

        }
    }

}
