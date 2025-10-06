/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3285;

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
        int casos = entrada.nextInt(), restante;
        long numero;
        String cadena;
        for (int i = 0; i < casos; i++) {
            numero = entrada.nextLong();
            cadena = entrada.next();
            restante = (int) (numero % cadena.length());
            if (numero == 0) {
                System.out.println(cadena);
            } else {
                System.out.println(cadena.substring(cadena.length() - restante).concat(cadena.substring(0, cadena.length() - restante)));
            }
        }
    }

}
