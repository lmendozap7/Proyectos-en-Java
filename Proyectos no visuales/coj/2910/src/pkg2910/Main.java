/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2910;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int cantDivs(int numero) {
        int suma = 0;
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                suma++;
            }
        }
        return suma;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Integer> lista = new ArrayList<>();
        for (int i = 1; i <= 1000000; i++) {
            System.out.print(cantDivs(i)+",");
//            lista.add(cantDivs(i));
        }
//        Scanner entrada = new Scanner(System.in);
//        int casos = entrada.nextInt();
//        for (int i = 0; i < casos; i++) {
//            int numero = entrada.nextInt();
//            List<Integer> copia = lista.subList(0, numero);
//            System.out.println(copia.indexOf(Collections.max(copia)) + 1);
//
//        }
    }

}
