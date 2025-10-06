/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2060;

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
            int cantidad = entrada.nextInt();
            if (cantidad == -1) {
                break;
            }
            int suma = 0;
            int contador = 0;
            for (int i = 0; i < cantidad; i++) {
                suma += entrada.nextInt();
                if (suma % 100 == 0) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }

}
