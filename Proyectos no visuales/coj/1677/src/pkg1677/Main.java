/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package pkg1677;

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
        int cantidad, paraLlevar, suma = 0;
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < casos; i++) {
            cantidad = entrada.nextInt();
            paraLlevar = entrada.nextInt();
            String tipo = entrada.next();
            for (int j = 0; j < cantidad; j++) {
                lista.add(entrada.nextInt());
            }
            if (tipo.equals("regular")) {
                for (int j = 0; j < paraLlevar; j++) {
                    suma += lista.remove(lista.indexOf(Collections.max(lista)));
                }
            } else {
                for (int j = 0; j < paraLlevar; j++) {
                    suma += lista.remove(lista.indexOf(Collections.min(lista)));
                }
            }
            System.out.println(suma);
            suma = 0;
            lista.clear();
        }
    }
    
}
