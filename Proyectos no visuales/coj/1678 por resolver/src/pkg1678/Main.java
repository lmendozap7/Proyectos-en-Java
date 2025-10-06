/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1678;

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
        int a, b, c;
        for (int i = 0; i < casos; i++) {
            a = entrada.nextInt();
            b = entrada.nextInt();
            c = entrada.nextInt();
            if (a < b + c && b < a + c && c < a + b) {
                lista.add(a + b + c);
            }

        }
        System.out.println(Collections.min(lista));
    }
}
