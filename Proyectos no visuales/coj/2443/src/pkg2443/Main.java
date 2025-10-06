/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2443;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static final int cantMax = 150;
    static int numPrimos, primos[] = new int[cantMax];
    static boolean esPrimo[] = new boolean[cantMax];

    static void criba() {
        for (int i = 2, j; i < cantMax; i++) {
            if (!esPrimo[i]) {
                primos[numPrimos++] = i;
                for (j = i + i; j < cantMax; j += i) {
                    esPrimo[j] = true;
                }
            }
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        criba();
        Scanner entrada = new Scanner(System.in);
        int objetos = entrada.nextInt();
        int caracteristicas = entrada.nextInt();
        int contPrimos;
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < objetos; i++) {
            contPrimos = 0;
            for (int j = 0; j < caracteristicas; j++) {
                if (!esPrimo[entrada.nextInt()]) {
                    contPrimos++;
                }
            }
            lista.add(contPrimos);
        }
        if (Collections.frequency(lista, Collections.max(lista)) > 1) {
            System.out.println("No winner");
        } else {
            System.out.println("Object " + (lista.indexOf(Collections.max(lista)) + 1) + " wins with " + Collections.max(lista) + " rare characteristics");
        }
    }

}
