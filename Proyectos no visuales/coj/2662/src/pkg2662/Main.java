/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2662;

import java.util.ArrayList;
import java.util.Arrays;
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
        int grupos = Integer.parseInt(entrada.nextLine()), mayor = 1;
        String[] arreglo;
        List<String> lista = new ArrayList<>(grupos);
        for (int i = 0; i < grupos; i++) {
            arreglo = entrada.nextLine().split(" ");
            Arrays.sort(arreglo);
            lista.add(Arrays.toString(arreglo));
        }
        for (String lista1 : lista) {
            mayor = Math.max(mayor, Collections.frequency(lista, lista1));
        }
        System.out.println(mayor);
    }
}
