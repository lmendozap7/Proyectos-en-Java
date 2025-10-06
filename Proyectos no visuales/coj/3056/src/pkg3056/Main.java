/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3056;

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
        String arreglo1[] = entrada.nextLine().split(" ");
        String arreglo2[] = entrada.nextLine().split(" ");
        int contador = 0;
        for (int i = 0; i < arreglo1.length; i++) {
            if (arreglo1[i].equals(arreglo2[i])) {
                contador++;
                break;
            }
        }
        if (contador == 0) {
            System.out.println("Y");
        } else {
            System.out.println("N");
        }
    }

}
