/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2758;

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
        int casas = entrada.nextInt();
        int tareas = entrada.nextInt();
        int arreglo[] = new int[tareas];
        for (int i = 0; i < tareas; i++) {
            arreglo[i] = entrada.nextInt();
        }
        int suma = arreglo[0];
        for (int i = 1; i < tareas; i++) {
            if (arreglo[i] > arreglo[i - 1]) {
                suma += arreglo[i] - arreglo[i - 1];
            }
            if (arreglo[i] < arreglo[i - 1]) {
                suma += casas - arreglo[i - 1] + arreglo[i];
            }
        }
        System.out.println(suma - 1);
    }

}


