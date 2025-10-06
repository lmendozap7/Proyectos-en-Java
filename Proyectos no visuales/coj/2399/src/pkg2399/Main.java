/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2399;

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
        int articulos = entrada.nextInt();
        int factor = entrada.nextInt();
        int cientificos = articulos;
        while (true) {
            float actual = (float) cientificos / articulos;
            if (actual > (float) factor - 1) {
                break;
            }
            cientificos++;
        }
        System.out.println(cientificos);
    }

}
