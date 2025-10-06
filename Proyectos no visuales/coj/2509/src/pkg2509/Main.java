/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2509;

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
        while (entrada.hasNext()) {
            String[] arreglo = entrada.next().split("x");
            float num1 = Integer.valueOf(arreglo[0]);
            float num2 = Integer.valueOf(arreglo[1]);
            if (num1 / num2 == (float) 1024 / 768) {
                System.out.println("Fill the screen.");
            }
            if (num1 / num2 > (float) 1024 / 768) {
                System.out.println("Vertically.");
            }
            if (num1 / num2 < (float) 1024 / 768) {
                System.out.println("Horizontally.");
            }
        }
    }
}
