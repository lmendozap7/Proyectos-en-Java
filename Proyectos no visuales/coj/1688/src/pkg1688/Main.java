/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1688;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static void dibujarRectangulo(int ancho, int alto) {
        for (int i = 0; i < alto; i++) {
            for (int j = 0; j < ancho; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    static void dibujarTriangulo(int altura) {
        int decremento = altura;
        int aumento = 1;
        for (int i = 0; i < altura; i++) {
            decremento--;
            for (int j = 0; j < decremento; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < aumento; j++) {
                System.out.print("*");
            }
            System.out.println("");
            aumento += 2;

        }
    }

    static void dibujarParalelogramo(int ancho, int alto) {
        int decremento = alto;
        for (int i = 0; i < alto; i++) {
            decremento--;
            for (int j = 0; j < decremento; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < ancho; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int categoria;
        boolean bandera = false;
        while (entrada.hasNextInt()) {
            categoria = entrada.nextInt();
            if (categoria == -1) {
                break;
            } else if (categoria == 1) {
                if (bandera) {
                    System.out.println("");
                }
                dibujarTriangulo(entrada.nextInt());
                bandera = true;
            } else if (categoria == 2) {
                if (bandera) {
                    System.out.println("");
                }
                dibujarParalelogramo(entrada.nextInt(), entrada.nextInt());
                bandera = true;
            } else {
                if (bandera) {
                    System.out.println("");
                }
                dibujarRectangulo(entrada.nextInt(), entrada.nextInt());
                bandera = true;
            }
        }
    }
}
