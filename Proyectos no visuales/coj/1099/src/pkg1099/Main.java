/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1099;

import java.util.Arrays;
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
        while (true) {
            int num1 = entrada.nextInt();
            if (num1 == 0) {
                break;
            }
            int num2 = entrada.nextInt();
            int num3 = entrada.nextInt();
            int[] arreglo = {num1, num2, num3};
            Arrays.sort(arreglo);
            if (Math.pow(arreglo[0], 2) + Math.pow(arreglo[1], 2) == Math.pow(arreglo[2], 2)) {
                System.out.println("right");
            } else {
                System.out.println("wrong");
            }

        }
    }

}
