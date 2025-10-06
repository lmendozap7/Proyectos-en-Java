/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1808;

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
        while (true) {
            String primero = entrada.next();
            if (primero.equals("X")) {
                break;
            }
            String segundo = entrada.next();
            int contador = 0;
            for (int i = 0; i < primero.length(); i++) {
                if (primero.charAt(i) != segundo.charAt(i)) {
                    contador++;
                }
            }
            System.out.println("Hamming distance is " + contador + ".");
        }

    }

}
