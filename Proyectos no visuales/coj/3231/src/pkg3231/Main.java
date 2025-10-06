/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3231;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        int cantidad = Integer.parseInt(entrada.readLine()), inicio, fin;
        StringBuilder concursantes = new StringBuilder();
        String cadena;
        for (int i = 0; i < cantidad; i++) {
            concursantes.append(entrada.readLine());
        }
        cantidad--;
        for (int i = 0; i < cantidad; i++) {
            cadena = entrada.readLine();
            inicio = concursantes.indexOf(cadena);
            fin = inicio + cadena.length();
            if (concursantes.toString().contains(cadena)) {
                concursantes.replace(inicio, fin, "");
            }
        }
        System.out.println(concursantes);
    }
}
