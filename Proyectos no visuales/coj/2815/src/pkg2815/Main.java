/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2815;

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
            String grande = entrada.next();
            StringBuilder quitar = new StringBuilder(grande);
            String chiquita = entrada.next();
            int suma = 0;
            while (quitar.toString().contains(chiquita)) {
                quitar.replace(quitar.indexOf(chiquita), quitar.indexOf(chiquita) + chiquita.length(), "");
                suma++;
            }
            System.out.println(suma);
        }
    }

}
