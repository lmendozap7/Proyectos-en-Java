/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1439;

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
            int estaciones = entrada.nextInt();
            if (estaciones == 0) {
                break;
            }
            int paradas[] = new int[estaciones];
            for (int i = 0; i < estaciones; i++) {
                paradas[i] = entrada.nextInt();
            }
            Arrays.sort(paradas);
            boolean bandera = false;
            for (int i = 1; i < paradas.length; i++) {
                if (paradas[i] - paradas[i - 1] > 200) {
                    bandera = true;
                    break;
                }
            }
            if (paradas[paradas.length - 1] > 1422) {
                bandera = true;
            }
            if (paradas[0] - 200 > 200 || 1422 - paradas[paradas.length - 1] > 200) {
                bandera = true;
            }
            if (!bandera) {
                System.out.println("POSSIBLE");
            } else {
                System.out.println("IMPOSSIBLE");
            }
        }
    }
}
