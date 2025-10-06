/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1950;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static String consonantes = "bcdfghjklmnpqrstvwxyz";
    static String vocales = "aeiou";

    static boolean contVocal(String cadena) {
        for (int i = 0; i < cadena.length(); i++) {
            if (vocales.contains(String.valueOf(cadena.charAt(i)))) {
                return true;
            }
        }
        return false;
    }

    static boolean tresConsecutivas(String cadena) {
        for (int i = 0; i < cadena.length() - 2; i++) {
            if ((consonantes.contains(String.valueOf(cadena.charAt(i))) && consonantes.contains(String.valueOf(cadena.charAt(i + 1))) && consonantes.contains(String.valueOf(cadena.charAt(i + 2))))) {
                return true;
            }
            if ((vocales.contains(String.valueOf(cadena.charAt(i))) && vocales.contains(String.valueOf(cadena.charAt(i + 1))) && vocales.contains(String.valueOf(cadena.charAt(i + 2))))) {
                return true;
            }
        }
        return false;
    }

    static boolean ocurrConsecutivas(String cadena) {
        for (int i = 0; i < cadena.length() - 1; i++) {
            if ((cadena.charAt(i) == cadena.charAt(i + 1))) {
                if ((cadena.charAt(i) != 'e' && cadena.charAt(i + 1) != 'e') && (cadena.charAt(i) != 'o' && cadena.charAt(i + 1) != 'o')) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        while (entrada.hasNext()) {
            String palabra = entrada.next();
            if (palabra.equals("end")) {
                break;
            } else {
                if (contVocal(palabra) && !tresConsecutivas(palabra) && !ocurrConsecutivas(palabra)) {
                    System.out.println("<" + palabra + ">" + " is acceptable.");
                } else {
                    System.out.println("<" + palabra + ">" + " is not acceptable.");
                }
            }
        }
    }

}
