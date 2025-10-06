/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1273;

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
            int cantidad = entrada.nextInt();
            int largo = entrada.nextInt();
            int ancho = entrada.nextInt();
            int fichas = 0;
            for (int j = 0; j <= cantidad + 1; j++) {
                fichas += j;
            }
            System.out.println(fichas * ancho * largo);
        }
    }

}
