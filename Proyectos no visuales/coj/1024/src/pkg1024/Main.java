/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1024;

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
            float longitud = Float.parseFloat(entrada.next());
            if (longitud == 0) {
                break;
            }
            int contador = 0;
            float sumatoria = 0;
            int sumar = 2;
            while (sumatoria < longitud) {
                contador++;
                sumatoria += (float) 1 / sumar;
                sumar++;
            }
            System.out.println(contador + " card(s)");
        }
    }

}
