/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1445;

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
            int num2 = entrada.nextInt();
            int num3 = entrada.nextInt();
            if (num1 == 0 && num2 == 0 && num3 == 0) {
                break;
            }
            if (num3 - num2 == num2 - num1) {
                System.out.println("AP " + (num3 * 2 - num2));
            } else {
                System.out.println("GP " + num3 * num3 / num2);
            }
        }
    }

}
