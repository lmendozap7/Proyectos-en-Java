/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1438;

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
        while (true) {
            int jack = entrada.nextInt();
            int jill = entrada.nextInt();
            if (jack == 0 && jill == 0) {
                break;
            }
            List<Integer> lista = new ArrayList<>();
            for (int i = 0; i < jack; i++) {
                lista.add(entrada.nextInt());
            }
            int suma = 0;
            for (int i = 0; i < jill; i++) {
                if (Collections.binarySearch(lista, entrada.nextInt()) >= 0) {
                    suma++;
                }
            }

            System.out.println(suma);
        }
    }
}
