/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1495;

import java.util.Scanner;
import java.util.Arrays;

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
        int captura = entrada.nextInt();
        int[] arregloFinal = new int[captura];
        for (int i = 0; i < captura; i++) {
            arregloFinal[i] = entrada.nextInt();
        }
        Arrays.sort(arregloFinal);
        for (int i = 0; i < captura; i++) {
            System.out.println(arregloFinal[i]);
        }
    }
}
