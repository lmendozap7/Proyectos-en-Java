/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2253;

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
        String linea;
        String patron = entrada.nextLine().replaceAll("\\.", "\\\\.");
        patron = patron.replaceAll("\\*", "\\.\\*");
        int casos = Integer.parseInt(entrada.nextLine());
        for (int i = 0; i < casos; i++) {
            linea = entrada.nextLine();
            if (linea.matches(patron)) {
                System.out.println(linea);
            }
        }
    }

}
