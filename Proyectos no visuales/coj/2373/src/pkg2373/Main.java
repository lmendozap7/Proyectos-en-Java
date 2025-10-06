/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2373;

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
        int a = entrada.nextInt();
        int b = entrada.nextInt();
        int c = entrada.nextInt();
        int d = entrada.nextInt();
        int cero = a / b + c / d;
        int una = c / a + d / b;
        int dos = d / c + b / a;
        int tres = b / d + a / c;
        int arreglo[] = {cero, una, dos, tres};
        Arrays.sort(arreglo);
        if (arreglo[3] == cero) {
            System.out.println("0");
        } else if (arreglo[3] == una) {
            System.out.println("1");
        } else if (arreglo[3] == dos) {
            System.out.println("2");
        } else {
            System.out.println("3");
        }
    }

}
