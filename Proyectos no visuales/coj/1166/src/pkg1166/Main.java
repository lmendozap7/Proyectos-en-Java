/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1166;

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
        int casos = entrada.nextInt(), contadorPar, contadorImpar;
        for (int i = 0; i < casos; i++) {
            contadorPar = 0;
            contadorImpar = 0;
            int cantidad = entrada.nextInt();
            for (int j = 0; j < cantidad; j++) {
                if (entrada.nextInt() % 2 == 0) {
                    contadorPar++;
                } else {
                    contadorImpar++;
                }
            }
            System.out.println(contadorPar + " even and " + contadorImpar + " odd.");

        }
    }
}
