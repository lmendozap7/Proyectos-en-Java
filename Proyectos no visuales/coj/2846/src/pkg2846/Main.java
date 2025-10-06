/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2846;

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
        for (int i = 0; i < casos; i++) {
            String cadena = entrada.next();
            int suma = 0;
            for (int j = 0; j < cadena.length(); j++) {
                suma += Integer.valueOf(String.valueOf(cadena.charAt(j)));
            }
            int deTres = Integer.parseInt(cadena.substring(cadena.length() - 3)) * 10;
            int resultado = suma + deTres;
            if (String.valueOf(resultado).length() == 4) {
                System.out.println(resultado);
            }
            if (String.valueOf(resultado).length() > 4) {
                System.out.println(String.valueOf(resultado).substring(String.valueOf(resultado).length() - 4));
            }
            if (String.valueOf(resultado).length() < 4) {
                System.out.println(resultado + 1000);
            }

        }
    }

}
