/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2563;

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
        while (entrada.hasNextLine()) {
            StringBuilder linea = new StringBuilder(entrada.nextLine());
            while (linea.toString().contains("#@")) {
                linea.delete(linea.indexOf("#@"), linea.lastIndexOf("@#") + 2);
            }
            System.out.println(linea);
        }
    }

}
