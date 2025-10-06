/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1825;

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
        int casos = Integer.parseInt(entrada.nextLine());
        for (int i = 0; i < casos; i++) {
            String[] palabras = entrada.nextLine().split(" ");
            System.out.print(palabras[0].substring(0, 3));
            for (int j = 1; j < palabras.length - 1; j++) {
                System.out.print(palabras[j] + "*");
            }
            System.out.print(palabras[palabras.length - 1]);
            System.out.print(palabras[0].substring(3, 6) + "\n");
        }
    }
}
