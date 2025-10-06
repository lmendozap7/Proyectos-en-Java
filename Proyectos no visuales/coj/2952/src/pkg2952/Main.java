/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2952;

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
        while (entrada.hasNextInt()) {
            int tanques = entrada.nextInt();
            int capacidades[] = new int[tanques];
            int cantPregs = entrada.nextInt();
            for (int i = 0; i < tanques; i++) {
                capacidades[i] = entrada.nextInt();
            }
            for (int i = 0; i < cantPregs; i++) {
                int pregunta = entrada.nextInt();
                int suma = 0;
                for (int j = 0; j < tanques; j++) {
                    suma += capacidades[j];
                    if (suma > pregunta) {
                        if (i != cantPregs - 1) {
                            System.out.print(j + 1 + " ");
                            break;
                        } else {
                            System.out.print(j + 1);
                            break;
                        }
                    }
                }
            }
            System.out.print("\n");
        }
    }
}
