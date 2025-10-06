/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1630;

import java.util.Arrays;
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
            int a = entrada.nextInt();
            int b = entrada.nextInt();
            if (a == 0 && b == 0) {
                break;
            }
            int[] ataque = new int[a];
            int[] defensa = new int[b];
            for (int i = 0; i < a; i++) {
                ataque[i] = entrada.nextInt();
            }
            for (int i = 0; i < b; i++) {
                defensa[i] = entrada.nextInt();
            }
            Arrays.sort(ataque);
            Arrays.sort(defensa);
            int contador = 0;
            for (int i = 0; i < ataque.length; i++) {
                if (ataque[i] < defensa[defensa.length - 2]) {
                    contador++;
                    break;
                }
            }
            if (contador == 1) {
                System.out.println("Y");
            } else {
                System.out.println("N");
            }
        }
    }

}
