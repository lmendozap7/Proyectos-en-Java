/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3026;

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
        int Xs[] = new int[casos];
        int Ys[] = new int[casos];
        for (int i = 0; i < casos; i++) {
            Xs[i] = entrada.nextInt();
            Ys[i] = entrada.nextInt();
        }
        Arrays.sort(Xs);
        Arrays.sort(Ys);
        System.out.printf("%.0f", Math.pow(Math.max(Ys[casos - 1] - Ys[0], Xs[casos - 1] - Xs[0]), 2));
    }

}
