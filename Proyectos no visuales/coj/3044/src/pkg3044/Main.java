/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3044;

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
        int suma1 = 0;
        for (int i = 0; i < 4; i++) {
            suma1 += entrada.nextInt();
        }
        int suma2 = 0;
        for (int i = 0; i < 4; i++) {
            suma2 += entrada.nextInt();
        }
        if (suma1 == suma2) {
            System.out.println("Tie");
        }
        if (suma1 > suma2) {
            System.out.println("Gunnar");
        }
        if (suma1 < suma2) {
            System.out.println("Emma");
        }

    }

}
