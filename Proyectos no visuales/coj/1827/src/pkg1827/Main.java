/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1827;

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
        List<Integer> lista = new ArrayList<>();
        int piratas, items, division, suma = 0;
        for (int i = 0; i < casos; i++) {
            piratas = entrada.nextInt();
            items = entrada.nextInt();
            for (int j = 0; j < items; j++) {
                lista.add(entrada.nextInt());
            }
            division = items / (piratas + 1);
            for (int j = 0; j < division; j++) {
                suma += lista.remove(lista.indexOf(Collections.max(lista)));
            }
            System.out.println(suma);
            lista.clear();
            suma = 0;
        }
    }

}
