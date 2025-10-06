/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3013;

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
            int paradas = entrada.nextInt();
            double personas = 0;
            double inicio = 0.5;
            for (int j = 0; j < paradas; j++) {
                personas += 0.5 + inicio;
                inicio = personas + 0.5;
            }
            System.out.println((int) personas);
        }
    }

}
