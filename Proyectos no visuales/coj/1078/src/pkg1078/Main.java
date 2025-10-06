/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1078;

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
        long suma;
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            suma = 0;
            int cantidadMeninos = entrada.nextInt();
            for (int j = 0; j < cantidadMeninos; j++) {
                suma += entrada.nextLong();
            }
            if (suma % cantidadMeninos == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
