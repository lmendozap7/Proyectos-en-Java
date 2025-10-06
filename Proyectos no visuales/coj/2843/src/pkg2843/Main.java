/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2843;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int mcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return mcd(b, a % b);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<Integer> lista = new ArrayList<>();
        while (entrada.hasNextInt()) {
            lista.add(entrada.nextInt());
        }
        int mayor = 0;
        for (int i = 0; i < lista.size(); i++) {
            for (int j = 0; j < lista.size(); j++) {
                if (i != j) {
                    mayor = Math.max(mcd(lista.get(i), lista.get(j)), mayor);
                }
            }
        }
        System.out.println(mayor);
    }

}
