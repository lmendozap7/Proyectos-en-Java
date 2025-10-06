/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2178;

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
        int cantidad = entrada.nextInt(), valor, sumatoria = 0;
        List<Integer> numeros = new ArrayList<>();
        List<Character> letras = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            numeros.add(entrada.nextInt());
            sumatoria += numeros.get(i);
        }
        Collections.sort(numeros);
        for (Integer numero : numeros) {
            if (numero % 2 == 0) {
                letras.add('P');
            } else {
                letras.add('I');
            }
        }
        if (Collections.frequency(letras, 'P') == letras.size()) {
            System.out.println("-1");
        } else if (sumatoria % 2 != 0) {
            System.out.println(sumatoria);
        } else {
            valor = numeros.get(letras.indexOf('I'));
            System.out.println(sumatoria - valor);
        }
    }

}
