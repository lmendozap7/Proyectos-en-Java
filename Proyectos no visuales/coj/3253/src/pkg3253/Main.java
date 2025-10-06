/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3253;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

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
        int casos = entrada.nextInt(), cantidad;
        Set<Integer> conjunto = new HashSet<>();
        for (int i = 0; i < casos; i++) {
            cantidad = entrada.nextInt();
            for (int j = 0; j < cantidad; j++) {
                conjunto.add(entrada.nextInt());
            }
        }
        System.out.println(conjunto.size());
    }

}
