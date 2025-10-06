/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2444;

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
        int sobrevivientes = 0;
        String numero;
        while (entrada.hasNextInt()) {
            numero = Integer.toBinaryString(entrada.nextInt());
            int contador = 0;
            for (int i = 0; i < numero.length(); i++) {
                if (numero.charAt(i) == '1') {
                    contador++;
                }
            }
            if (contador % 2 == 0) {
                sobrevivientes++;
            }
        }
        System.out.println(sobrevivientes);
    }

}
