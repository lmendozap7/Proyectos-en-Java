/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2413;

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
        if (casos >= 0 && casos <= 100) {
            for (int i = 0; i < casos; i++) {
                String cadena=entrada.next();
                if (cadena.endsWith("0")||cadena.endsWith("5")) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }

        }

    }
}
