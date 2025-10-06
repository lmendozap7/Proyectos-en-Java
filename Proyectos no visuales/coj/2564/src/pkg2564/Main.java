/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2564;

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
        String cadena;
        for (int i = 0; i < casos; i++) {
            cadena = Long.toBinaryString(entrada.nextLong());
            if (cadena.contains("1") && cadena.contains("0")) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

    }

}
