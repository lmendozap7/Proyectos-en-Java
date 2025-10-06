/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1490;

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
        int cantidadInicial, tiradasQueQuedan, ganadores;
        for (int i = 0; i < casos; i++) {
            cantidadInicial = entrada.nextInt();
            tiradasQueQuedan = cantidadInicial + 1;
            ganadores = cantidadInicial / 2 + 1;
            System.out.printf("%.6f\n", 1 - (double) ganadores / tiradasQueQuedan);
        }
    }

}
