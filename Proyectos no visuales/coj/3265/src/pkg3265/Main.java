/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3265;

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
        String[] arreglo = entrada.nextLine().split(" ");
        int longitud = arreglo.length - 1;
        for (int i = 0; i < longitud; i++) {
            if ("kroketten".equalsIgnoreCase(arreglo[i])) {
                System.out.print("croqueta ");
            } else {
                System.out.print(arreglo[i] + " ");
            }
        }
        if (arreglo[longitud].equalsIgnoreCase("kroketten")) {
            System.out.print("croqueta");
        } else {
            System.out.println(arreglo[longitud]);
        }
    }

}
