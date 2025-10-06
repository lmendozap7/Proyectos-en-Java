/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2799;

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
        int angulo1 = entrada.nextInt();
        int angulo2 = entrada.nextInt();
        int angulo3 = entrada.nextInt();
        if (angulo1 + angulo2 + angulo3 != 180) {
            System.out.println("Error");
        } else {
            if (angulo1 == angulo2 && angulo1 == angulo3) {
                System.out.println("Equilateral");
            } else if (angulo1 == angulo2 || angulo2 == angulo3 || angulo1 == angulo3) {
                System.out.println("Isosceles");
            } else if (angulo1 != angulo2 && angulo1 != angulo3 && angulo2 != angulo3) {
                System.out.println("Scalene");
            }
        }
    }
}
