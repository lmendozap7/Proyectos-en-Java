/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3137;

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
        int a, b, c;
        for (int i = 0; i < casos; i++) {
            a = entrada.nextInt();
            b = entrada.nextInt();
            c = entrada.nextInt();
            if ((a + b == c) || (a - b == c) || (a * b == c) || (b != 0 && a / b == c) || (b != 0 && a % b == c)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

}
