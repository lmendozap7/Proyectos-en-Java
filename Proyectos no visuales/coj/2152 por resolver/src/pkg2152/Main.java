/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2152;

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
        int casos = entrada.nextInt();
        int contador = 0;
        for (int i = 0; i < casos; i++) {
            char[] arreglo = entrada.next().toCharArray();
            for (int j = 0; j < arreglo.length; j++) {
                if (arreglo[j] != '-') {
                    contador += Integer.valueOf(Character.toString(arreglo[j]));
                }

            }
            System.out.println(contador);
            contador = 0;
        }

    }
}
