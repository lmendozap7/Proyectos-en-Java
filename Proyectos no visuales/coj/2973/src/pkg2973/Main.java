/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2973;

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
        int cantidad;
        List<Long> lista, ceros;
        StringBuilder numero1, numero2;
        long numero;
        while (entrada.hasNextInt()) {
            cantidad = entrada.nextInt();
            if (cantidad == 0) {
                break;
            }
            lista = new ArrayList<>();
            ceros = new ArrayList<>();
            numero1 = new StringBuilder();
            numero2 = new StringBuilder();
            for (int i = 0; i < cantidad; i++) {
                numero = entrada.nextLong();
                if (numero != 0) {
                    lista.add(numero);
                } else {
                    ceros.add(numero);
                }
            }
            Collections.sort(lista);
            if (lista.size() % 2 == 0) {
                for (int i = 0; i < lista.size(); i += 2) {
                    numero1.append(lista.get(i));
                    numero2.append(lista.get(i + 1));
                }
            } else {
                for (int i = 0; i < lista.size() - 1; i += 2) {
                    numero1.append(lista.get(i));
                    numero2.append(lista.get(i + 1));
                }
                numero1.append(lista.get(lista.size() - 1));
            }
            while (!ceros.isEmpty()) {
                numero1.insert(1, '0');
                ceros.remove(ceros.size() - 1);
                if (!ceros.isEmpty()) {
                    numero2.insert(1, '0');
                    ceros.remove(ceros.size() - 1);
                }
            }
            System.out.println(Long.valueOf(numero1.toString()) + Long.valueOf(numero2.toString()));
        }
    }
}
