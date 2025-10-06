/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1456;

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
        int longitud = entrada.nextInt();
        Set<Integer> uniques = new HashSet<>();
        Set<Integer> dups = new HashSet<>();
        for (int j = 0; j < longitud; j++) {
            int numero = entrada.nextInt();
            if (!uniques.add(numero)) {
                dups.add(numero);
            }
        }
        uniques.removeAll(dups);
        System.out.println(uniques.toString().subSequence(1, uniques.toString().length() - 1));
    }

}
