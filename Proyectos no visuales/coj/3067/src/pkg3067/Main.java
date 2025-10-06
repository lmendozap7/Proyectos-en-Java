/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3067;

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
        int cantidad = entrada.nextInt();
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            lista.add(entrada.nextInt());
        }
        int preg1 = entrada.nextInt();
        int preg2 = entrada.nextInt();
        for (int i = 0; i < preg1; i++) {
            if (lista.contains(entrada.nextInt())) {
                System.out.println(":)");
            } else {
                System.out.println(":(");
            }
        }
        Collections.sort(lista);
        for (int i = 0; i < preg2; i++) {
            System.out.println(lista.get(entrada.nextInt() - 1));
        }
    }
    
}
