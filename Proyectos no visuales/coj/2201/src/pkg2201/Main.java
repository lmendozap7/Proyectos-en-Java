/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2201;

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
        int contador = 0, calculo;
        String numero;
        while (entrada.hasNext()) {
            contador++;
            numero = entrada.next();
            calculo = 3 * (Integer.parseInt(String.valueOf(numero.charAt(0))) + Integer.parseInt(String.valueOf(numero.charAt(3))) + Integer.parseInt(String.valueOf(numero.charAt(5))) + Integer.parseInt(String.valueOf(numero.charAt(8))) + Integer.parseInt(String.valueOf(numero.charAt(10))) + Integer.parseInt(String.valueOf(numero.charAt(12))));
            calculo += Integer.parseInt(String.valueOf(numero.charAt(2))) + Integer.parseInt(String.valueOf(numero.charAt(4))) + Integer.parseInt(String.valueOf(numero.charAt(6))) + Integer.parseInt(String.valueOf(numero.charAt(9))) + Integer.parseInt(String.valueOf(numero.charAt(11)));
            for (int i = 0; i < 10; i++) {
                if ((calculo + i) % 10 == 0) {
                    System.out.println("Case #" + contador + ": " + i);
                    break;
                }
            }

        }

    }

}
