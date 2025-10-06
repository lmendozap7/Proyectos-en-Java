/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1552;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int fibonacci(int numero) {
        if (numero < 2) {
            return numero;
        } else {
            return fibonacci(numero - 1) + fibonacci(numero - 2);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        long contador;
        for (int i = 0; i < casos; i++) {
            contador = 0;
            int m = entrada.nextInt();
            int n = entrada.nextInt();
            for (int j = m; j <= n; j++) {
                contador += fibonacci(j) % 1000000007;
            }
            System.out.println(contador % 1000000007);
        }
    }

}
