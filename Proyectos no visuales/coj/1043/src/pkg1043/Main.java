/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1043;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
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
            int numero = entrada.nextInt();
            int sumatoria = 0;
            List<Integer> lista = new ArrayList<>();
            for (int j = 14; j >= 0; j--) {
                if (sumatoria == numero) {
                    break;
                } else {
                    if (sumatoria + Math.pow(2, j) <= numero) {
                        sumatoria += Math.pow(2, j);
                        lista.add(j);
                    }
                }
            }
            Collections.sort(lista);
            for (Integer lista1 : lista) {
                System.out.print(lista1 + " ");
            }
            System.out.println();
        }
    }

}
