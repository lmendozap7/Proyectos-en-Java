/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1156;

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
        int entero;
        while (entrada.hasNext()) {
            entero = entrada.nextInt();
            if (entero == 42) {
                break;
            } else {
                System.out.println(entero);
            }
        }

    }

}
