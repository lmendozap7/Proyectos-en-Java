/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1918;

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
        int casos = entrada.nextInt(), contador, cantidad;
        String cadena;
        for (int i = 0; i < casos; i++) {
            contador = 0;
            cantidad = entrada.nextInt();
            for (int j = 1; j <= cantidad; j++) {
                cadena = String.valueOf(j);
                cadena = cadena.replaceAll("1|0", "");
                if (cadena.isEmpty()) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }
}
