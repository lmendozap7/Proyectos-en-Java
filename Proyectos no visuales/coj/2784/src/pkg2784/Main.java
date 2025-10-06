/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2784;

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
        int casos = entrada.nextInt();
        int alturas[] = new int[casos];
        for (int j = 0; j < alturas.length; j++) {
            alturas[j] = entrada.nextInt();
        }
        Arrays.sort(alturas);
        System.out.print(alturas[alturas.length - 1]);
        for (int i = 0; i < alturas.length - 1; i++) {
            System.out.print(" " + alturas[i]);
        }

    }

}
