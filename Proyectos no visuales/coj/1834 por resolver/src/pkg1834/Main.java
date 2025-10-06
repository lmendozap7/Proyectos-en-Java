/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1834;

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
            int inicio = entrada.nextInt();
            int fin = entrada.nextInt();
            int a = entrada.nextInt();
            int d = entrada.nextInt();
            int contador = 0;
            for (int j = inicio; j <= fin; j++) {
                if (j % a != 0 && j % (a + d) != 0 && j % (a + 2 * d) != 0 && j % (a + 3 * d) != 0 && j % (a + 4 * d) != 0) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }

}
