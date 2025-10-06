/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2374;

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
        String a = entrada.next();
        String b = entrada.next();
        if (a.contains("6")) {
            a = a.replace('6', '5');
        }
        if (b.contains("6")) {
            b = b.replace('6', '5');
        }
        System.out.print(Integer.valueOf(a) + Integer.valueOf(b) + " ");
        if (a.contains("5")) {
            a = a.replace('5', '6');
        }
        if (b.contains("5")) {
            b = b.replace('5', '6');
        }
        System.out.print(Integer.valueOf(a) + Integer.valueOf(b));
    }

}
