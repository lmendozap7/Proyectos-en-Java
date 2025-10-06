/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1180;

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
        String respuestas[] = new String[casos];
        String cadena = "";
        for (int i = 0; i < casos; i++) {
            int reyes = entrada.nextInt();   //1
            int reinas = entrada.nextInt();   //1
            int torres = entrada.nextInt();   //2
            int alfiles = entrada.nextInt();   //2
            int caballos = entrada.nextInt();   //2
            int peones = entrada.nextInt();     //8

            if (reyes > 1) {
                reyes = -(reyes - 1);
            } else {
                reyes = 1 - reyes;
            }
            cadena = cadena.concat(String.valueOf(reyes));
            if (reinas > 1) {
                reinas = -(reinas - 1);
            } else {
                reinas = 1 - reinas;
            }
            cadena = cadena.concat(" " + String.valueOf(reinas));
            if (torres > 2) {
                torres = -(torres - 2);
            } else {
                torres = 2 - torres;
            }
            cadena = cadena.concat(" " + String.valueOf(torres));
            if (alfiles > 2) {
                alfiles = -(alfiles - 2);
            } else {
                alfiles = 2 - alfiles;
            }
            cadena = cadena.concat(" " + String.valueOf(alfiles));
            if (caballos > 2) {
                caballos = -(caballos - 2);
            } else {
                caballos = 2 - caballos;
            }
            cadena = cadena.concat(" " + String.valueOf(caballos));
            if (peones > 8) {
                peones = -(peones - 8);
            } else {
                peones = 8 - peones;
            }
            cadena = cadena.concat(" " + String.valueOf(peones));

            respuestas[i] = cadena;
            cadena="";
        }
        for (String respuesta : respuestas) {
            System.out.println(respuesta);
        }
    }

}
