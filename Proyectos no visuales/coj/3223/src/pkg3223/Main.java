/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3223;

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
        int contador, numero;
        for (int i = 0; i < casos; i++) {
            numero = entrada.nextInt();
            contador = 0;
            for (int j = 1; j <= numero; j++) {
                if (numero % j == 0) {
                    contador+=j;
                }
            }
            System.out.println(contador);
        }
    }
}
