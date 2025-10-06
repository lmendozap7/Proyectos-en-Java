/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1212;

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
            String cadena = entrada.nextLine();
            if (cadena.equals("*")) {
                break;
            }
            int contador = 0;
            cadena = cadena.substring(1);
            String[] medidas = cadena.split("/");
            for (String medida : medidas) {
                float duracion = 0;
                for (int j = 0; j < medida.length(); j++) {
                    if (medida.charAt(j) == 'W') {
                        duracion++;
                    }
                    if (medida.charAt(j) == 'H') {
                        duracion += (float) 1 / 2;
                    }
                    if (medida.charAt(j) == 'Q') {
                        duracion += (float) 1 / 4;
                    }
                    if (medida.charAt(j) == 'E') {
                        duracion += (float) 1 / 8;
                    }
                    if (medida.charAt(j) == 'S') {
                        duracion += (float) 1 / 16;
                    }
                    if (medida.charAt(j) == 'T') {
                        duracion += (float) 1 / 32;
                    }
                    if (medida.charAt(j) == 'X') {
                        duracion += (float) 1 / 64;
                    }
                }
                if (duracion == 1) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }

}
