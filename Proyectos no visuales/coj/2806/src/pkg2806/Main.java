/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2806;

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
        int digitos = entrada.nextInt();
        int cantidad = entrada.nextInt();
        String numero = entrada.next();
        List<Character> lista = new ArrayList<>();
        for (int i = 0; i < digitos; i++) {
            lista.add(numero.charAt(i));
        }
        for (int i = 0; i < cantidad; i++) {
            lista.remove(Collections.min(lista));
        }
        for (Character lista1 : lista) {
            System.out.print(lista1);
        }
    }

}
