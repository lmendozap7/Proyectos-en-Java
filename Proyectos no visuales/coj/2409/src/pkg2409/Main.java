/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2409;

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
        String nombre = entrada.next();
        long ojoIzq = entrada.nextInt();
        long ojoDer = entrada.nextInt();
        if (Math.max(ojoDer, ojoIzq) == ojoIzq) {
            System.out.println(nombre + " " + (ojoIzq - ojoDer));
        } else {
            System.out.println(nombre + " " + (ojoDer - ojoIzq));
        }

    }

}
