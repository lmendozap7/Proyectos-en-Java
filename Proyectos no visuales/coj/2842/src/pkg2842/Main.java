/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2842;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    public static boolean esPrimo(int entero) {
        if (entero == 2 || entero == 3 || entero == 5) {
            return true;
        }
        if (String.valueOf(entero).endsWith("1") || String.valueOf(entero).endsWith("3") || String.valueOf(entero).endsWith("7") || String.valueOf(entero).endsWith("9")) {
            while
        }

    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            int a = entrada.nextInt();
            int b = entrada.nextInt();
            int contador = 0;
            for (int j = a; j <= b; j++) {
                StringBuilder reverso = new StringBuilder(String.valueOf(j)).reverse();
                if (esPrimo(j) && String.valueOf(j).equals(reverso.toString())) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }

}
