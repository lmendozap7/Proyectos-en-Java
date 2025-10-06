/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1132;

import java.util.Scanner;

/**
 *
 * @author alberto
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        int numero;
        double raiz;
        int suma ;
        for (int i = 0; i < casos; i++) {
            suma = 1;
            numero = entrada.nextInt();
            if (numero == 1) {
                System.out.println("0");
            } else {
                raiz = Math.sqrt(numero);
                for (int j = 2; j <= raiz; j++) {
                    if (numero % j == 0) {
                        if (j == raiz) {
                            suma += j;
                        } else {
                            suma += j + numero / j;
                        }
                    }
                }
                System.out.println(suma);
            }
            
        }
    }
}
