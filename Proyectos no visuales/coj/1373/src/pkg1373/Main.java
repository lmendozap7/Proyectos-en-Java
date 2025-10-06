/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1373;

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
        System.out.println(casos + "\n");
        for (int k = 0; k < casos; k++) {
            int cantidad = entrada.nextInt();
            List<Integer> lista = new ArrayList<>();
            for (int i = 0; i < cantidad; i++) {
                lista.add(entrada.nextInt());
            }
            System.out.println(cantidad);
            Collections.sort(lista);
            for (int i = 0; i < lista.size() - 2; i++) {
                System.out.print(lista.get(i) + " ");
            }
            System.out.println(lista.get(lista.size() - 1) + " " + lista.get(lista.size() - 2));
            Collections.reverse(lista);
            for (int i = 0; i < lista.size() - 2; i++) {
                System.out.print(lista.get(i) + " ");
            }
            if (k != casos - 1) {
                System.out.println(lista.get(lista.size() - 1) + " " + lista.get(lista.size() - 2) + "\n");
            } else {
                System.out.println(lista.get(lista.size() - 1) + " " + lista.get(lista.size() - 2) );
            }
        }
    }
}
