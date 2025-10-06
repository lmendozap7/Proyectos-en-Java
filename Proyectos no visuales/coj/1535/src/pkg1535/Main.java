/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1535;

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
        System.out.println("Lumberjacks:");
        for (int i = 0; i < casos; i++) {
            int arreglo[] = new int[10];
            int contMenor = 0;
            int contMayor = 0;
            for (int j = 0; j < 10; j++) {
                arreglo[j] = entrada.nextInt();
            }
            for (int j = 1; j < 10; j++) {
                if (arreglo[j - 1] < arreglo[j]) {
                    contMenor++;
                }
                if (arreglo[j - 1] > arreglo[j]) {
                    contMayor++;
                }
            }
            if (contMenor == 0 || contMayor == 0) {
                System.out.println("Ordered");
            } else {
                System.out.println("Unordered");
            }
        }
    }

}
