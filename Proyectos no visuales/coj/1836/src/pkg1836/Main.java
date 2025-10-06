/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1836;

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
        String numero = entrada.next();
        double valor;
        String parte1 = numero.substring(1, numero.indexOf("X"));
        String parte2 = numero.substring(numero.indexOf("X") + 1);
        for (int i = 0; i < 10; i++) {
            valor = Double.valueOf(parte1.concat(String.valueOf(i)).concat(parte2));
            if (valor % 11 == 0) {
                System.out.println("$"+parte1.concat(String.valueOf(i)).concat(parte2));
                break;
            }
        }
    }
}
