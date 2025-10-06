/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1539;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static String convertir(String secuencia) {
        secuencia = secuencia.replace('3', 'E');
        secuencia = secuencia.replace('0', 'O');
        secuencia = secuencia.replace('1', 'I');
        secuencia = secuencia.replace('4', 'A');
        secuencia = secuencia.replace('9', 'P');
        secuencia = secuencia.replace('8', 'B');
        secuencia = secuencia.replace('5', 'S');
        secuencia = secuencia.replace('7', 'T');
        secuencia = secuencia.replace('2', 'Z');
        secuencia = secuencia.replace('6', 'G');
        return secuencia;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String secuencia = "";
        Scanner entrada = new Scanner(System.in);
        int casos = Integer.parseInt(entrada.nextLine());
        for (int i = 0; i < casos; i++) {
            if (i != casos - 1) {
                while (true) {
                    String cadena = entrada.nextLine();
                    if (cadena.equals("")) {
                        break;
                    }
                    if (secuencia.isEmpty()) {
                        secuencia = secuencia.concat(cadena);
                    } else {
                        secuencia = secuencia.concat("\n" + cadena);
                    }
                }
            } else {
                while (entrada.hasNextLine()) {
                    String cadena = entrada.nextLine();
                    if (cadena.equals("")) {
                        break;
                    }
                    if (secuencia.isEmpty()) {
                        secuencia = secuencia.concat(cadena);
                    } else {
                        secuencia = secuencia.concat("\n" + cadena);
                    }
                }
            }
            System.out.println(convertir(secuencia));
            secuencia = "";
            if (i < casos - 1) {
                System.out.println("");
            }
        }
    }

}
