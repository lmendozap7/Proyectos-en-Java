/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package problema1312;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Problema1312 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int r1 = entrada.nextInt();
        int s = entrada.nextInt();
        System.out.println(2 * s - r1);
    }

}
