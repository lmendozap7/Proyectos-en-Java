/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1925;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static long procesar(String cadena) {
        StringBuilder numero = new StringBuilder(cadena);
        int longitud = numero.length() - 1;
        while (numero.charAt(longitud) == '0') {
            numero.deleteCharAt(longitud);
            longitud--;
        }
        numero.reverse();
        return Long.valueOf(numero.toString());
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cantidad = entrada.nextInt();
        List<Long> lista = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            lista.add(procesar(entrada.next()));
        }
        Collections.sort(lista);
        for (Long lista1 : lista) {
            System.out.println(lista1);
        }
    }

}
