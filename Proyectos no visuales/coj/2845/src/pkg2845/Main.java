/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2845;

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
        double x, y;
        while (true) {
            x = entrada.nextDouble();
            y = entrada.nextDouble();
            if (x == 0 && y == 0) {
                System.out.println("AXIS");
                break;
            }
            if ((x == 0 && y != 0) || (x != 0 && y == 0)) {
                System.out.println("AXIS");
                continue;
            }
            if (x > 0 && y > 0) {
                System.out.println("Q1");
                continue;
            }
            if (x < 0 && y > 0) {
                System.out.println("Q2");
                continue;
            }
            if (x < 0 && y < 0) {
                System.out.println("Q3");
                continue;
            }
            if (x > 0 && y < 0) {
                System.out.println("Q4");
            }
        }
    }
}
