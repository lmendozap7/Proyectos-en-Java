/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1238;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int factorial(int numero) {
        if (numero == 0) {
            return 1;
        } else {
            return factorial(numero - 1) * numero;

        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int calculo;
        while (true) {
            String numero = entrada.next();
            if (Integer.parseInt(numero) == 0) {
                break;
            } else {
                calculo = 0;
                int longitud = numero.length();
                for (int j = 0; j < numero.length(); j++) {
                    calculo += Integer.parseInt(String.valueOf(numero.charAt(j))) * factorial(longitud);
                    longitud--;
                }
                System.out.println(calculo);
                
            }
        }
    }
}
