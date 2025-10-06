/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2663;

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
        int casos = entrada.nextInt(), inicio, fin, longitud, contador;
        boolean bandera;
        String cadena;
        for (int i = 0; i < casos; i++) {
            inicio = entrada.nextInt();
            fin = entrada.nextInt();
            contador = 0;
            for (int j = inicio; j <= fin; j++) {
                cadena = String.valueOf(j);
                longitud = cadena.length();
                bandera = false;
                for (int k = 1; k < longitud; k++) {
                    if (cadena.charAt(k) <= cadena.charAt(k - 1)) {
                        bandera = true;
                        break;
                    }
                }
                if (!bandera) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }

}
