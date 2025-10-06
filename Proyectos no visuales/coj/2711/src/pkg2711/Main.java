/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2711;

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
        int shinigamis = entrada.nextInt();
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < shinigamis; i++) {
            lista.add(entrada.nextInt());
        }
        for (int i = 0; i < shinigamis; i++) {
            System.out.println(lista.indexOf(Collections.max(lista)) + 1);
            lista.set(lista.indexOf(Collections.max(lista)), 0);
        }
    }

}
