/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1902;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    static String rellenar(String cadena, int cantidad) {
        StringBuilder relleno = new StringBuilder(cadena);
        while (relleno.length() < cantidad) {
            relleno.insert(0, "0");
        }
        return relleno.toString();
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        String genero, ciudad, pais, aleatorio, fecha[];
        StringBuilder completo = new StringBuilder();
        for (int i = 0; i < casos; i++) {
            genero = entrada.next();
            fecha = entrada.next().split("/");
            ciudad = entrada.next();
            pais = entrada.next();
            aleatorio = entrada.next();
            completo.append(genero);
            completo.append("-");
            completo.append(rellenar(fecha[2], 4));
            completo.append("-");
            completo.append(rellenar(fecha[1], 2));
            completo.append("-");
            completo.append(rellenar(fecha[0], 2));
            completo.append("-");
            completo.append(rellenar(ciudad, 4));
            completo.append("-");
            completo.append(rellenar(pais, 3));
            completo.append("-");
            completo.append(rellenar(aleatorio, 4));
            System.out.println(completo);
            completo.delete(0, 26);
        }
    }

}
