/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1506;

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
        String correcto = entrada.next();
        int alumnos = entrada.nextInt();
        for (int i = 0; i < alumnos; i++) {
            float contador = 0;
            String cadena = entrada.next();
            for (int j = 0; j < longitud; j++) {
                if (cadena.charAt(j) != '#') {
                    if (cadena.charAt(j) == correcto.charAt(j)) {
                        contador++;
                    } else {
                        contador -= 0.25;
                    }
                }
            }
            System.out.printf("%.2f\n", contador);
        }

    }

}
