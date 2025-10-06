/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3080;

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
            String arreglo[] = new String[5];
            for (int j = 0; j < 5; j++) {
                arreglo[j] = entrada.next();
            }
            switch (arreglo[1]) {
                case "+":
                    if (Integer.valueOf(arreglo[0]) + Integer.valueOf(arreglo[2]) == Integer.valueOf(arreglo[4])) {
                        System.out.println("Yes");
                    } else {
                        System.out.println("No");
                    }
                    break;
                case "-":
                    if (Integer.valueOf(arreglo[0]) - Integer.valueOf(arreglo[2]) == Integer.valueOf(arreglo[4])) {
                        System.out.println("Yes");
                    } else {
                        System.out.println("No");
                    }
                    break;
                case "*":
                    if (Integer.valueOf(arreglo[0]) * Integer.valueOf(arreglo[2]) == Integer.valueOf(arreglo[4])) {
                        System.out.println("Yes");
                    } else {
                        System.out.println("No");
                    }
                    break;
                case "/":
                    if (Integer.valueOf(arreglo[2]) != 0 && Integer.valueOf(arreglo[0]) / Integer.valueOf(arreglo[2]) == Integer.valueOf(arreglo[4])) {
                        System.out.println("Yes");
                    } else {
                        System.out.println("No");
                    }
                    break;
                default:
                    System.out.println("No");
                    break;
            }
        }
    }
}
