/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2961;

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
        int primero = entrada.nextInt();
        int segundo = entrada.nextInt();
        int suma1 = 0;
        int suma2 = 0;
        for (int i = 0; i < primero; i++) {
            suma1 += entrada.nextInt();
        }
        for (int i = 0; i < segundo; i++) {
            suma2 += entrada.nextInt();
        }
        if (suma1 == suma2) {
            System.out.println("tie");
        }
        if (suma1 > suma2) {
            System.out.println("first win");
        }
        if (suma1 < suma2) {
            System.out.println("second win");
        }
    }

}
