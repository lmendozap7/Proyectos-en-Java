/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1484;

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
        String[] arreglo = new String[casos];
        for (int i = 0; i < casos; i++) {
            arreglo[i] = entrada.next();
        }
        String maximo = arreglo[0];
        int posicion=0;
        for (int i = 1; i < arreglo.length; i++) {
            if (Float.parseFloat(maximo) <= Float.parseFloat(arreglo[i])) {
                maximo = arreglo[i];
                posicion=i+1;
            }
        }
        System.out.println(posicion);
    }
}
