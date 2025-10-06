/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3140;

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
        List<Integer> lista = new ArrayList<>();
        while (entrada.hasNextInt()) {
            lista.add(entrada.nextInt());
        }
        Collections.sort(lista);
        for (Integer lista1 : lista) {
            System.out.println(lista1);
        }
    }

}
