/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1050;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int mcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return mcd(b, a % b);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int contador = 0;
        Scanner entrada = new Scanner(System.in);
        int numero = entrada.nextInt();
        for (int i = 1; i <= numero; i++) {
            if (mcd(numero, i) == 1) {
                contador++;
            }
        }
        System.out.println(contador);
    }

}
