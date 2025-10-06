/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1285;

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
        int equipos = entrada.nextInt();
        int ids[] = new int[equipos];
        int resueltos[] = new int[equipos];
        for (int i = 0; i < equipos; i++) {
            ids[i] = entrada.nextInt();
            resueltos[i] = entrada.nextInt();
        }
        for (int i = 1; i < equipos; i++) {
            int aux = resueltos[i];
            int aux2 = ids[i];
            int j = i - 1;
            while (j >= 0 && aux > resueltos[j]) {
                resueltos[j + 1] = resueltos[j];
                ids[j + 1] = ids[j];
                j--;
            }
            resueltos[j + 1] = aux;
            ids[j + 1] = aux2;
        }
        for (int i = 0; i < equipos; i++) {
            System.out.println(ids[i] + " " + resueltos[i]);
        }
    }

}
