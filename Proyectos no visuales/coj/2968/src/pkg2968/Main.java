/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2968;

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
        for (int i = 0; i < casos; i++) {
            int perros[] = new int[6];
            int suma = 0;
            for (int j = 0; j < 6; j++) {
                perros[j] = entrada.nextInt();
                suma += perros[j];
            }
            if (suma % 2 == 0) {
                for (int j = 0; j < perros.length; j++) {
                    if (perros[j] > suma / 2) {
                        System.out.println("Tobby no puede cruzar");
                        break;
                    }
                }
                System.out.println("Tobby puede cruzar");
            } else {
                System.out.println("Tobby no puede cruzar");
            }
        }
    }

}
