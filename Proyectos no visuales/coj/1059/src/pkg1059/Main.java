/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1059;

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
        int numero, contador, longitud;
        Scanner entrada = new Scanner(System.in);
        while (true) {
            contador = 0;
            numero = entrada.nextInt();
            if (numero == 0) {
                break;
            }
            String binario = Integer.toBinaryString(numero);
            longitud=binario.length();
            for (int i = 0; i < longitud; i++) {
                if (binario.charAt(i) == '1') {
                    contador++;
                }
            }
            System.out.println("The parity of " + binario + " is " + contador + " (mod 2).");
        }
    }
}
