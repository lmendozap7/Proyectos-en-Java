/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1328;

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
            int estudiantes = entrada.nextInt();
            int[] notas = new int[estudiantes];
            for (int j = 0; j < notas.length; j++) {
                notas[j] = entrada.nextInt();
            }
            int total = 0;
            for (int j = 0; j < estudiantes; j++) {
                notas[j] = notas[j] + entrada.nextInt();
                total += notas[j];
            }
            float promedio = (float) total / estudiantes;
            int contador = 0;
            for (int j = 0; j < notas.length; j++) {
                if (notas[j] < promedio) {
                    contador++;
                }
            }
            System.out.println(contador);

        }
    }

}
