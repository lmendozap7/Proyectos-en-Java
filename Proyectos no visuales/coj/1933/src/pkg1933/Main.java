/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1933;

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
        while (true) {
            int hijos = entrada.nextInt();
            int hijas = entrada.nextInt();
            if (hijos == 0 && hijas == 0) {
                break;
            }
            System.out.println(hijos + hijas);
        }
    }
}
