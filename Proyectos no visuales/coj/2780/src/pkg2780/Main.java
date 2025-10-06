/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2780;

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
        int contador = 0, numero = entrada.nextInt();
        for (int i = 1; i < 500; i++) {
            for (int j = i + 1; j <= 500; j++) {
                if (Math.pow(j, 2) - Math.pow(i, 2) == numero) {
                    contador++;
                }
            }
        }
        System.out.println(contador);
    }

}
