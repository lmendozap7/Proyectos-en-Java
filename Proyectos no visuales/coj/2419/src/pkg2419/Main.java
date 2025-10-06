/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2419;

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
        int casos = Integer.parseInt(entrada.nextLine()), cantidad;
        List<String> lista = new ArrayList<>();
        for (int i = 0; i < casos; i++) {
            cantidad = Integer.parseInt(entrada.nextLine());
            for (int j = 0; j < cantidad; j++) {
                lista.add(entrada.nextLine());
            }
            Collections.sort(lista);
            while (!lista.isEmpty()) {
                System.out.print(lista.get(0).charAt(0));
                if (lista.get(0).substring(1).isEmpty()) {
                    lista.remove(0);
                } else {
                    lista.set(0, lista.get(0).substring(1));
                }
                Collections.sort(lista);
            }
            System.out.println("");
            lista.clear();
        }
    }

}
