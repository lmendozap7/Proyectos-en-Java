/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1362;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int mcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return mcd(b, a % b);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        while (true) {
            int a = entrada.nextInt();
            int b = entrada.nextInt();
            int c = entrada.nextInt();
            if (a == 0 && b == 0 && c == 0) {
                break;
            }
            if (c % mcd(a, b) == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }

        }
    }

}
