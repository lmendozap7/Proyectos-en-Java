/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2757;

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
        int acumulador, mayor = Integer.MIN_VALUE;
        int ancho = entrada.nextInt();
        int altura = entrada.nextInt();
        int profundidad = entrada.nextInt();
        int matriz[][][] = new int[ancho][altura][profundidad];
        for (int i = 0; i < ancho; i++) {
            for (int j = 0; j < altura; j++) {
                for (int k = 0; k < profundidad; k++) {
                    matriz[i][j][k] = entrada.nextInt();
                }
            }
        }
        for (int i = 0; i < ancho; i++) {
            acumulador = 0;
            for (int j = 0; j < altura; j++) {
                for (int k = 0; k < profundidad; k++) {
                    acumulador += matriz[i][j][k];
                }
            }
            mayor = Math.max(mayor, acumulador);
        }
        for (int i = 0; i < altura; i++) {
            acumulador = 0;
            for (int j = 0; j < ancho; j++) {
                for (int k = 0; k < profundidad; k++) {
                    acumulador += matriz[j][i][k];
                }
            }
            mayor = Math.max(mayor, acumulador);
        }
        for (int i = 0; i < profundidad; i++) {
            acumulador = 0;
            for (int j = 0; j < altura; j++) {
                for (int k = 0; k < ancho; k++) {
                    acumulador += matriz[k][j][i];
                }
            }
            mayor = Math.max(mayor, acumulador);
        }
        System.out.println(mayor);

    }

}
