/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2951;

import java.util.Arrays;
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
        int casos = entrada.nextInt();
        Set<String> conjunto = new HashSet<>(casos);
        for (int i = 0; i < casos; i++) {
            char[] arreglo = entrada.next().toCharArray();
            Arrays.sort(arreglo);
            conjunto.add(Arrays.toString(arreglo));
        }
        System.out.println(conjunto.size());

    }

}
