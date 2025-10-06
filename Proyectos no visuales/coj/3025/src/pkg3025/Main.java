/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3025;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int sumaAnterior(int indice, int[] arreglo) {
        int sumaAnterior = 0;
        for (int i = 0; i < indice; i++) {
            sumaAnterior += arreglo[i];
        }
        return sumaAnterior;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int longitud = entrada.nextInt();
        int resultado[] = new int[longitud];
        int salida[] = new int[longitud];
        for (int i = 0; i < longitud; i++) {
            resultado[i] = entrada.nextInt();
        }
        for (int i = 0; i < longitud; i++) {
            if (i == 0) {
                salida[i] = resultado[i];
            } else {
                salida[i] = (i + 1) * resultado[i] - sumaAnterior(i, salida);
            }
        }
        for (int i = 0; i < salida.length; i++) {
            System.out.print(salida[i] + " ");
        }
    }

}
