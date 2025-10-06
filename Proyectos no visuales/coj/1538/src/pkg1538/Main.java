/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1538;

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
        double suma;
        for (int i = 1; i <= casos; i++) {
            suma = 0;
            for (int j = 0; j < 12; j++) {
                suma += entrada.nextDouble();
            }
            System.out.printf("%d $%,.2f%n", i, suma / 12);
        }
    }

}
