/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1855;

import java.util.ArrayList;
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
        int casos = entrada.nextInt(), cantidad, numero;
        boolean bandera = false;
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < casos; i++) {
            cantidad = entrada.nextInt();
            for (int j = 0; j < cantidad; j++) {
                numero = entrada.nextInt();
                lista.add(numero);
                if (lista.indexOf(numero) < lista.size() - 1 && lista.indexOf(numero) != -1) {
                    System.out.println(numero);
                    bandera = true;
                }
            }
            if (!bandera) {
                System.out.println("Not found!");
            }
            bandera = false;
        }
    }
}
