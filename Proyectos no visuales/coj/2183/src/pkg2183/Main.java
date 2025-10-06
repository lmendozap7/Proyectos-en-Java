/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2183;

import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        Scanner entrada = new Scanner(System.in);
        int casos = Integer.valueOf(entrada.nextLine()), par, impar;
        String cadena;
        for (int i = 0; i < casos; i++) {
            par = 0;
            impar = 0;
            cadena = entrada.nextLine();
            for (int j = 0; j < cadena.length(); j++) {
                if (cadena.charAt(j) % 2 == 0) {
                    par++;
                } else {
                    impar++;
                }
            }
            if (impar < par) {
                System.out.println("Even");
            } else {
                System.out.println("Odd");
            }
        }
    }
}
