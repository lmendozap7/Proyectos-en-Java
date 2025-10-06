/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2380;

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
        int rango = entrada.nextInt();
        int contador = 0;
        int general = 0;
        for (int i = 0; i < rango; i++) {
            String binario = Integer.toBinaryString(entrada.nextInt());
            for (int j = 0; j < binario.length(); j++) {
                if (binario.charAt(j) == '1') {
                    contador++;
                }
            }
            general += contador;
            contador = 0;

        }
        System.out.println(general);
    }

}
