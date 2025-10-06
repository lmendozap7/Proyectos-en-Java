/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1197;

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
        String[] a = entrada.next().split("\\.");
        String[] b = entrada.next().split("\\.");
        int suma = 0;
        if (!a[0].equals(b[0])) {
            suma = (Integer.valueOf(a[0]) - Integer.valueOf(b[0])) * (int) Math.pow(255, 3);
        }
        if (!a[1].equals(b[1])) {
            if (Integer.valueOf(a[1]) > Integer.valueOf(b[1])) {
                suma += (Integer.valueOf(a[1]) - Integer.valueOf(b[1])) * (int) Math.pow(255, 2);
            } else if (Integer.valueOf(a[1]) < Integer.valueOf(b[1])) {
                suma -= (Integer.valueOf(a[1]) - Integer.valueOf(b[1])) * (int) Math.pow(255, 2);
            }
        }
        if (!a[2].equals(b[2])) {
            if (Integer.valueOf(a[2]) > Integer.valueOf(b[2])) {
                suma += (Integer.valueOf(a[2]) - Integer.valueOf(b[2])) * 255;
            } else if (Integer.valueOf(a[2]) < Integer.valueOf(b[2])) {
                suma -= (Integer.valueOf(a[2]) - Integer.valueOf(b[2])) * 255;
            }
        }
        if (!a[3].equals(b[3])) {
            if (Integer.valueOf(a[3]) > Integer.valueOf(b[3])) {
                suma += (Integer.valueOf(a[3]) - Integer.valueOf(b[3]));
            } else if (Integer.valueOf(a[3]) < Integer.valueOf(b[3])) {
                suma -= (Integer.valueOf(a[3]) - Integer.valueOf(b[3]));
            }
        }
        System.out.println(suma + 1);
    }
}
