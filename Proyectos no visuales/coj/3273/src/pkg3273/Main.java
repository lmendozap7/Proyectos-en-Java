/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3273;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static final int cantMax = 999984;
    static int numPrimos, primos[] = new int[cantMax], esPrimo[] = new int[cantMax];

    static void criba() {
        for (int i = 2, j; i < cantMax; i++) {
            if (esPrimo[i] == 0) {
                primos[numPrimos++] = i;
                for (j = i + i; j < cantMax; j += i) {
                    esPrimo[j] = 1;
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
        int casos = entrada.nextInt();
        String numero;
        boolean bandera;
        List<String> listaParecidos = new ArrayList<>();
        for (int i = 0; i < casos; i++) {
            numero = entrada.next();
            bandera = false;
            for (int j = 0; j < 78498; j++) {
                if (String.valueOf(primos[j]).startsWith(numero)) {
                    listaParecidos.add(String.valueOf(primos[j]));
                    bandera = true;
                }
            }
            Collections.sort(listaParecidos);
            if (bandera) {
                System.out.println(listaParecidos.get(0));
            } else {
                System.out.println("NO");
            }
            listaParecidos.clear();
        }
    }

}
