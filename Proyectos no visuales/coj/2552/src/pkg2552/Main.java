/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2552;

import java.util.Arrays;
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
        int candidatos = entrada.nextInt();
        int arreglo[] = new int[candidatos];
        double total = 0;
        for (int i = 0; i < candidatos; i++) {
            arreglo[i] = entrada.nextInt();
            total += arreglo[i];
        }
        Arrays.sort(arreglo);
        double ultimo = arreglo[arreglo.length - 1] / total;
        double penultimo = arreglo[arreglo.length - 2] / total;
        if (ultimo >= 0.45 || (ultimo >= 0.4 && ultimo - penultimo >= 0.1)) {
            System.out.println(1);
        } else {
            System.out.println(2);
        }
    }

}
