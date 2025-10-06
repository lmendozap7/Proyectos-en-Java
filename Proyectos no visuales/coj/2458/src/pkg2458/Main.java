/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2458;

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
        while (entrada.hasNextInt()) {
            int numero = entrada.nextInt();
            if (numero == 0) {
                break;
            }
            int sumatoria = 0;
            for (int i = 1; i <= numero; i++) {
                if (sumatoria == numero) {
                    sumatoria = i;
                    break;
                } else if (sumatoria > numero) {
                    sumatoria = i - 1;
                    break;
                }
                sumatoria += i;
            }
            System.out.println(sumatoria);
        }
    }
}
