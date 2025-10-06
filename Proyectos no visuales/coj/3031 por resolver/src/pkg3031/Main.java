/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3031;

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
            int numerador = entrada.nextInt();
            int denominador = entrada.nextInt();
            if (numerador == 0 && denominador == 0) {
                break;
            } else {
                System.out.println(numerador / denominador + " " + numerador % denominador + " / " + denominador);
            }
        }
    }
}
