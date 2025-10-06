/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2652;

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
        int hembras = entrada.nextInt(), varones = entrada.nextInt(), seVan = entrada.nextInt(), contador = 0;
        while (hembras + varones - 3 >= seVan && hembras > 1 && varones > 0) {
            contador++;
            hembras -= 2;
            varones--;
        }
        System.out.println(contador);
    }
}
