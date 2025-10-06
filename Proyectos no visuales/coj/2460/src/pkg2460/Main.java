/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2460;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static int cantidadUnos(int numero) {
        String cadena = Integer.toBinaryString(numero);
        int contador = 0;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == '1') {
                contador++;
            }
        }
        return contador;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cantidad;
        int numero;
        int acumulador;
        while (entrada.hasNextInt()) {
            numero = entrada.nextInt();
            acumulador = numero + 1;
            cantidad = cantidadUnos(numero);
            while (cantidad != cantidadUnos(acumulador)) {
                acumulador++;
            }
            System.out.println(acumulador);
        }
    }

}
