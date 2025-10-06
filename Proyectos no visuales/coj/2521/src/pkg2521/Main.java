/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2521;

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
        while (entrada.hasNext()) {
            String cadena = entrada.nextLine();
            if (cadena.equals("0 0 0")||cadena.equals("1 1 1")) {
                System.out.println("*");
            }
            if (cadena.equals("0 1 1")||cadena.equals("1 0 0")) {
                System.out.println("A");
            }
            if (cadena.equals("0 1 0")||cadena.equals("1 0 1")) {
                System.out.println("B");
            }
            if (cadena.equals("0 0 1")||cadena.equals("1 1 0")) {
                System.out.println("C");
            }

        }
    }

}
