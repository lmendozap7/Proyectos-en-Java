/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2148;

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
        for (int i = 0; i < casos; i++) {
            int a = entrada.nextInt();
            int b = entrada.nextInt();
            int c = entrada.nextInt();
            int discriminante = (int) (Math.pow(b, 2) - 4 * a * c);
            if (discriminante >= 0) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
        }
    }

}
