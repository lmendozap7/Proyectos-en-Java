/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2263;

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
        for (int i = 0; i < casos; i++) {
            List<Integer> lista = new ArrayList<>();
            StringBuilder cadena = new StringBuilder(entrada.next());
            while (!cadena.toString().isEmpty()) {
                int contador = 0;
                while (cadena.charAt(0) == ':') {
                    cadena.deleteCharAt(0);
                    contador++;
                }
                while (cadena.charAt(0) == ')') {
                    cadena.deleteCharAt(0);
                    if (cadena.toString().isEmpty()) {
                        contador++;
                        break;
                    }
                    contador++;
                }
                lista.add(contador);
            }
            if (lista.indexOf(Collections.max(lista)) % 2 == 0) {
                System.out.println("Jennifer");
            } else {
                System.out.println("Alan");
            }
        }
    }

}
