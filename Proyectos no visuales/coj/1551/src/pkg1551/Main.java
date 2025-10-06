/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1551;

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
        int a, b, c, contador = 0;
        while (entrada.hasNextInt()) {
            a = entrada.nextInt();
            b = entrada.nextInt();
            c = entrada.nextInt();
            contador++;
            if (a + b == c) {
                System.out.println("Case " + contador + ": " + a + "+" + b + "=" + c);
                continue;
            }
            if (a == b + c) {
                System.out.println("Case " + contador + ": " + a + "=" + b + "+" + c);
                continue;
            }
            if (a - b == c) {
                System.out.println("Case " + contador + ": " + a + "-" + b + "=" + c);
                continue;
            }
            if (a == b - c) {
                System.out.println("Case " + contador + ": " + a + "=" + b + "-" + c);
                continue;
            }
            if (a * b == c) {
                System.out.println("Case " + contador + ": " + a + "*" + b + "=" + c);
                continue;
            }
            if (a == b * c) {
                System.out.println("Case " + contador + ": " + a + "=" + b + "*" + c);
                continue;
            }
            if (a / b == c) {
                System.out.println("Case " + contador + ": " + a + "/" + b + "=" + c);
                continue;
            }
            if (a == b / c) {
                System.out.println("Case " + contador + ": " + a + "=" + b + "/" + c);
            }
        }
    }

}
