/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2928;

import java.math.BigInteger;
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
        StringBuilder cadena;
        BigInteger cuadrado;
        String digito, cadenaCuadrado;
        int repeticiones, longitud, suma;
        while (true) {
            suma = 0;
            digito = entrada.next();
            repeticiones = entrada.nextInt();
            if ("0".equals(digito) && repeticiones == 0) {
                break;
            } else {
                cadena = new StringBuilder(repeticiones);
                for (int i = 0; i < repeticiones; i++) {
                    cadena.append(digito);
                }
                cuadrado = new BigInteger(cadena.toString()).pow(2);
                cadenaCuadrado = cuadrado.toString();
                longitud = cadenaCuadrado.length();
                for (int i = 0; i < longitud; i++) {
                    suma += Integer.valueOf(String.valueOf(cadenaCuadrado.charAt(i)));
                }
                System.out.println(suma);
            }
        }
    }
    
}
