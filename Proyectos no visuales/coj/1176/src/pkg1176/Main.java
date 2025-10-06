/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1176;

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
        int ternario;
        StringBuilder cadena = new StringBuilder();
        while (true) {
            int numero = entrada.nextInt();
            if (numero < 0) {
                break;
            }
            while (numero > 0) {
                ternario = numero % 3;
                numero /= 3;
                cadena.append(String.valueOf(ternario));
            }
            System.out.println(cadena.reverse().toString());
            cadena.replace(0, cadena.length(), "");

        }
    }
}
