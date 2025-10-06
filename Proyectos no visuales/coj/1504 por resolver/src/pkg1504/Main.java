/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1504;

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
        for (int i = 0; i < casos; i++) {
            int contador = 0;
            int a = entrada.nextInt();
            int b = entrada.nextInt();
            for (int j = a; j <= b; j++) {
                String cadena = String.valueOf(j);
                if (cadena.contains("0") || cadena.contains("2") || cadena.contains("4") || cadena.contains("6") || cadena.contains("8")) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }
}
