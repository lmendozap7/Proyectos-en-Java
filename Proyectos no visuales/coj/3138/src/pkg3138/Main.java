/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3138;

import java.io.PrintWriter;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    static PrintWriter out=new PrintWriter(System.out);
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        int filas, columnas;
        for (int i = 0; i < casos; i++) {
            filas = entrada.nextInt();
            columnas = entrada.nextInt();
            int matriz[][] = new int[filas][columnas];
            for (int j = 0; j < filas; j++) {
                for (int k = 0; k < columnas; k++) {
                    matriz[j][k] = entrada.nextInt();
                }
            }
            for (int j = 0; j < columnas; j++) {
                for (int k = 0; k < filas; k++) {
                    out.print(matriz[k][j] + " ");
                }
                out.println();
            }

        }
        out.close();
    }

}
