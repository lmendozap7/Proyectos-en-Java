/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2147;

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
            String cadena = entrada.next();
            int cantidad = entrada.nextInt();
            System.out.println(cadena.substring(cadena.length() - (cantidad % cadena.length()), cadena.length()).concat(cadena.substring(0, cadena.length() - (cantidad % cadena.length()))));
        }
    }

}
