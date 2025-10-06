/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2616;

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
        int casos = entrada.nextInt(), acumulador, contador, total;
        for (int i = 1; i <= casos; i++) {
            contador = 0;
            acumulador = 0;
            total = entrada.nextInt();
            while (acumulador < total) {
                if (acumulador + 6 <= total) {
                    acumulador += 6;
                    contador++;
                } else if (acumulador + 5 <= total) {
                    acumulador += 5;
                    contador++;
                } else if (acumulador + 3 <= total) {
                    acumulador += 3;
                    contador++;
                } else {
                    acumulador++;
                    contador++;
                }
            }
            System.out.printf("Case %d: %d\n", i, contador);
        }
    }

}
