/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3157;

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
        int longitud = entrada.nextInt();
        String cadena = entrada.next();
        long contadorW = 0, contadorO = 0, contadorC = 0;
        for (int i = longitud - 1; i > -1; i--) {
            if (cadena.charAt(i) == 'W') {
                contadorW++;
            } else if (cadena.charAt(i) == 'O') {
                contadorO += contadorW;
            } else {
                contadorC += contadorO;
            }
        }
        System.out.println(contadorC);
    }
}
