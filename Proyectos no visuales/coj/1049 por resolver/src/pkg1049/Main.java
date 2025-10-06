/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1049;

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
        int numero = Math.abs(entrada.nextInt());
        int contador = 0;
        if (numero < 10000) {
            for (int i = 1; i <= numero; i++) {
                contador += i;
            }
        }
        System.out.println(contador);

    }

}
