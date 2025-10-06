/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1259;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static boolean esDivisible(String linea, int numero, int base) {
        int valor = 0, longitud = linea.length();
        for (int i = 0; i < longitud; i++) {
            valor = (base * valor + (linea.charAt(i) - '0')) % numero;
        }
        return (valor % numero == 0);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            if (esDivisible(entrada.next(), 4, 3)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }

        }
    }

}
