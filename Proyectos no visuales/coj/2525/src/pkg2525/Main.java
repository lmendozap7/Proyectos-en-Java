/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2525;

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
        int fueron, regresaron;
        boolean bandera;
        List<Integer> lista = new ArrayList<>();
        while (entrada.hasNextInt()) {
            fueron = entrada.nextInt();
            regresaron = entrada.nextInt();
            bandera = false;
            for (int i = 0; i < regresaron; i++) {
                lista.add(entrada.nextInt());
            }
            for (int i = 1; i <= fueron; i++) {
                if (!lista.contains(i)) {
                    System.out.print(i + " ");
                    bandera = true;
                }
            }
            if (!bandera) {
                System.out.println("*");
            } else {
                System.out.println("");
            }
        }
    }

}
