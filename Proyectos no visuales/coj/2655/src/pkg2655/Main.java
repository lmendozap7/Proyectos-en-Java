/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2655;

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
        boolean bandera = false;
        for (int i = 1; i < 6; i++) {
            String palabra = entrada.next();
            if (palabra.contains("FBI")) {
                System.out.print(i+" ");
                bandera = true;
            }
        }
        if (!bandera) {
            System.out.println("HE GOT AWAY!");
        }
    }

}
