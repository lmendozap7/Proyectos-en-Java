/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1662;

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
        for (int i = 1; i <= casos; i++) {
            System.out.print("Case " + i + ": ");
            StringBuilder numero = new StringBuilder();
            char[] palabra = entrada.next().toCharArray();
            for (int j = 0; j < palabra.length - 1; j++) {
                if (Character.isLetter(palabra[j])) {
                    char temporal = palabra[j];
                    for (int k = j + 1; k < palabra.length; k++) {
                        if (Character.isDigit(palabra[k])) {
                            numero.append(palabra[k]);
                        } else {
                            j = k - 1;
                            break;
                        }
                    }
                    for (int k = 0; k < Integer.parseInt(numero.toString()); k++) {
                        System.out.print(temporal);
                    }
                    numero = new StringBuilder();
                }
            }
            System.out.print("\n");
        }
    }
}
