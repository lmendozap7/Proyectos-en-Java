/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1189;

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
        int contador = 0;

        while (true) {
            String numero = entrada.next();
            if (numero.equals("0")) {
                break;
            } else {
                char[] arreglo = new char[numero.length()];
                for (int i = 0; i < arreglo.length; i++) {
                    arreglo[i] = numero.charAt(i);
                }
                int descuento = arreglo.length;
                for (int i = 0; i < arreglo.length; i++) {
                    descuento--;
                    contador += (int) Integer.valueOf(String.valueOf(arreglo[i])) * (Math.pow(2, descuento + 1) - 1);

                }
            }
            System.out.println(contador);
            contador = 0;
        }
    }

}
