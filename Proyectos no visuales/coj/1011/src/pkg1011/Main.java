/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1011;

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
            int cantBuenos = entrada.nextInt();
            int cantMalos = entrada.nextInt();
            int buenos = 0;
            int malos = 0;
            for (int j = 0; j < cantBuenos; j++) {
                buenos = Math.max(buenos, entrada.nextInt());
            }
            for (int j = 0; j < cantMalos; j++) {
                malos = Math.max(malos, entrada.nextInt());
            }
            if (malos < buenos) {
                System.out.println("Godzilla");
            } else {
                System.out.println("MechaGodzilla");
            }
        }

    }

}
