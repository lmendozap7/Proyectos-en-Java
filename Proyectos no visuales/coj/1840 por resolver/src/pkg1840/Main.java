/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1840;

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
            String password = entrada.next();
            String arreglo[] = new String[password.length()];
            for (int j = 0; j < arreglo.length; j++) {
                arreglo[j] = String.valueOf(password.charAt(j));
            }
            int b = 0;
            int r = 0;
            int o = 0;
            int k = 0;
            int e = 0;
            int n = 0;
            for (String arreglo1 : arreglo) {
                if ("B".equals(arreglo1)) {
                    b++;
                }
                if ("R".equals(arreglo1)) {
                    r++;
                }
                if ("O".equals(arreglo1)) {
                    o++;
                }
                if ("K".equals(arreglo1)) {
                    k++;
                }
                if ("E".equals(arreglo1)) {
                    e++;
                }
                if ("N".equals(arreglo1)) {
                    n++;
                }
            }
            if (b == r && b == o && b == k && b == e && b == n) {
                System.out.println("No Secure");
            } else {
                System.out.println("Secure");
            }
        }
    }

}
