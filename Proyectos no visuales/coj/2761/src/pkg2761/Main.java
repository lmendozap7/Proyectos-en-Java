/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2761;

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
        List<String> blancas = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            if (i % 2 == 1) {
                blancas.add("A" + i);
                blancas.add("C" + i);
                blancas.add("E" + i);
                blancas.add("G" + i);
            } else {
                blancas.add("B" + i);
                blancas.add("D" + i);
                blancas.add("F" + i);
                blancas.add("H" + i);
            }
        }
        int contBlancas = 0;
        int contNegras = 0;
        int cantidad = entrada.nextInt();
        for (int i = 0; i < cantidad; i++) {
            if (blancas.contains(entrada.next())) {
                contBlancas++;
            } else {
                contNegras++;
            }
        }
        System.out.println(Math.max(contBlancas, contNegras) - Math.min(contBlancas, contNegras));
    }
    
}
