/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3251;

import java.util.Arrays;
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
        char[] numero = entrada.next().toCharArray();
        int contador = 0;
        int longitud = numero.length;
        if (Arrays.toString(numero).contains("0")) {
            for (int i = 0; i < longitud; i++) {
                contador += (int) numero[i];
            }
            if (contador % 3 == 0) {
                Arrays.sort(numero);
                for (int i = longitud - 1; i >= 0; i--) {
                    System.out.print(numero[i]);
                }
            } else {
                System.out.println("-1");
            }
        } else {
            System.out.println("-1");
        }
    }

}
