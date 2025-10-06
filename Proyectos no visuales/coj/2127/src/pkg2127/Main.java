/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2127;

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
        while (entrada.hasNextLine()) {
            String cadena = entrada.nextLine().toLowerCase();
            if (cadena.contains("problem")) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
    
}
