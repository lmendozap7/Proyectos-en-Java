/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1651;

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
        int numeros = entrada.nextInt();
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < numeros; i++) {
            lista.add(entrada.nextInt());
        }
        int consultas = entrada.nextInt();
        for (int i = 0; i < consultas; i++) {
            int a = entrada.nextInt();
            int b = entrada.nextInt();
            if (a == b) {
                System.out.println(lista.get(a - 1));
            } else if (a < b) {
                System.out.println(Collections.min(lista.subList(a - 1, b)));
            } else if (a > b) {
                System.out.println(Collections.min(lista.subList(b - 1, a)));
            }
        }
    }
}
