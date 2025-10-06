/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2735;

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
        int oro[] = new int[7];
        int plata[] = new int[7];
        int bronce[] = new int[7];
        int posiciones[] = {1, 2, 3, 4, 5, 6, 7};
        for (int i = 0; i < 7; i++) {
            oro[i] = entrada.nextInt();
            plata[i] = entrada.nextInt();
            bronce[i] = entrada.nextInt();
        }
        for (int i = 0; i < 7; i++) {
            int aux1 = bronce[i];
            int aux2 = posiciones[i];
            int aux3 = oro[i];
            int aux4 = plata[i];
            int j = i - 1;
            while (j >= 0 && aux1 > bronce[j]) {
                bronce[j + 1] = bronce[j];
                posiciones[j + 1] = posiciones[j];
                oro[j + 1] = oro[j];
                plata[j + 1] = plata[j];
                j--;
            }
            bronce[j + 1] = aux1;
            posiciones[j + 1] = aux2;
            oro[j + 1] = aux3;
            plata[j + 1] = aux4;
        }
        for (int i = 0; i < 7; i++) {
            int aux1 = bronce[i];
            int aux2 = posiciones[i];
            int aux3 = oro[i];
            int aux4 = plata[i];
            int j = i - 1;
            while (j >= 0 && aux4 > plata[j]) {
                bronce[j + 1] = bronce[j];
                posiciones[j + 1] = posiciones[j];
                oro[j + 1] = oro[j];
                plata[j + 1] = plata[j];
                j--;
            }
            bronce[j + 1] = aux1;
            posiciones[j + 1] = aux2;
            oro[j + 1] = aux3;
            plata[j + 1] = aux4;
        }
        for (int i = 0; i < 7; i++) {
            int aux1 = bronce[i];
            int aux2 = posiciones[i];
            int aux3 = oro[i];
            int aux4 = plata[i];
            int j = i - 1;
            while (j >= 0 && aux3 > oro[j]) {
                bronce[j + 1] = bronce[j];
                posiciones[j + 1] = posiciones[j];
                oro[j + 1] = oro[j];
                plata[j + 1] = plata[j];
                j--;
            }
            bronce[j + 1] = aux1;
            posiciones[j + 1] = aux2;
            oro[j + 1] = aux3;
            plata[j + 1] = aux4;
        }
        for (int i = 0; i < 7; i++) {
            System.out.println("Facultad " + posiciones[i] + " " + oro[i] + " " + plata[i] + " " + bronce[i]);
        }
    }
}
