/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1318;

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
        int[] arreglo = new int[]{entrada.nextInt(), entrada.nextInt(), entrada.nextInt()};
        Arrays.sort(arreglo);
        int a = arreglo[0];
        int b = arreglo[1];
        int c = arreglo[2];
        String orden = entrada.next();
        switch (orden) {
            case "ABC":
                System.out.println(a + " " + b + " " + c);
                break;
            case "ACB":
                System.out.println(a + " " + c + " " + b);
                break;
            case "BAC":
                System.out.println(b + " " + a + " " + c);
                break;
            case "BCA":
                System.out.println(b + " " + c + " " + a);
                break;
            case "CAB":
                System.out.println(c + " " + a + " " + b);
                break;
            case "CBA":
                System.out.println(c + " " + b + " " + a);
                break;
        }

    }

}
