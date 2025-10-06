/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3277;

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
        int cantidad = entrada.nextInt();
        int semillas[] = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            semillas[i] = entrada.nextInt();
        }
        Arrays.sort(semillas);
        boolean bandera = false;
        int intervalo = semillas[1] - semillas[0];
        for (int i = 0; i < cantidad - 1; i++) {
            if (semillas[i + 1] - semillas[i] != intervalo) {
                bandera = true;
                break;
            }
        }
        if (bandera) {
            System.out.println("NO");
        } else {
            System.out.println("YES");
        }
    }

}
