/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1566;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    public static int totalBolas(int pisos) {
        int bolas = 0;
        for (int i = 1; i <= pisos; i++) {
            bolas += Math.pow(i, 2);
        }
        return bolas;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        while (true) {
            int numero = entrada.nextInt();
            if (numero == 0) {
                break;
            } else {
                System.out.println(totalBolas(numero));
            }
        }
    }
}
