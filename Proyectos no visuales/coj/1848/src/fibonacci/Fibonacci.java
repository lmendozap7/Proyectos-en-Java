/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fibonacci;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Fibonacci {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] fib = new int[10005];
        fib[0] = 0;
        fib[1] = 1;
        for (int i = 2; i < 10005; i++) {
            fib[i] = (fib[i - 1] + fib[i - 2]) % 10000;
        }
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            int numero = entrada.nextInt();
            System.out.println(fib[numero - 2] + " " + fib[numero - 1] + " " + fib[numero]);
        }
    }

}
