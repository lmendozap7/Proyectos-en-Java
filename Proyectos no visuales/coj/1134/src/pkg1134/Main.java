/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1134;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static String quitarInicio(String cadena, int cantidad) {
        StringBuilder palabra = new StringBuilder(cadena);
        for (int i = 0; i < cantidad; i++) {
            palabra.deleteCharAt(0);
        }
        return palabra.toString();
    }

    static String quitarFinal(String cadena, int cantidad) {
        StringBuilder palabra = new StringBuilder(cadena);
        for (int i = 0; i < cantidad; i++) {
            palabra.deleteCharAt(palabra.length() - 1);
        }
        return palabra.toString();
    }

    static void escribirSufijo(boolean er, boolean ing, boolean ize, boolean s, boolean tion, String palabra) {
        if (er) {
            System.out.print("one who ".concat(palabra).concat("s"));
        } else if (ing) {
            System.out.print("to actively ".concat(palabra));
        } else if (ize) {
            System.out.print("change into ".concat(palabra));
        } else if (s) {
            System.out.print("multiple instances of ".concat(palabra));
        } else if (tion) {
            System.out.print("the process of ".concat(palabra).concat("ing"));
        } else {
            System.out.print(palabra);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        String palabra;
        boolean anti, post, pre, re, un, er, ing, ize, s, tion;
        for (int i = 0; i < casos; i++) {
            palabra = entrada.next();
            anti = palabra.startsWith("anti");
            post = palabra.startsWith("post");
            pre = palabra.startsWith("pre");
            re = palabra.startsWith("re");
            un = palabra.startsWith("un");
            er = palabra.endsWith("er");
            ing = palabra.endsWith("ing");
            ize = palabra.endsWith("ize");
            s = palabra.endsWith("s");
            tion = palabra.endsWith("tion");
            if (anti) {
                palabra = quitarInicio(palabra, 4);
            } else if (post) {
                palabra = quitarInicio(palabra, 4);
            } else if (pre) {
                palabra = quitarInicio(palabra, 3);
            } else if (re) {
                palabra = quitarInicio(palabra, 2);
            } else if (un) {
                palabra = quitarInicio(palabra, 2);
            }
            if (er) {
                palabra = quitarFinal(palabra, 2);
            } else if (ing) {
                palabra = quitarFinal(palabra, 3);
            } else if (ize) {
                palabra = quitarFinal(palabra, 3);
            } else if (s) {
                palabra = quitarFinal(palabra, 1);
            } else if (tion) {
                palabra = quitarFinal(palabra, 4);
            }
            if (anti) {
                System.out.print("against ");
                escribirSufijo(er, ing, ize, s, tion, palabra);
                System.out.println("");
            } else if (post) {
                System.out.print("after ");
                escribirSufijo(er, ing, ize, s, tion, palabra);
                System.out.println("");
            } else if (pre) {
                System.out.print("before ");
                escribirSufijo(er, ing, ize, s, tion, palabra);
                System.out.println("");
            } else if (re) {
                escribirSufijo(er, ing, ize, s, tion, palabra);
                System.out.println(" again");
            } else if (un) {
                System.out.print("not ");
                escribirSufijo(er, ing, ize, s, tion, palabra);
                System.out.println("");
            } else {
                escribirSufijo(er, ing, ize, s, tion, palabra);
                System.out.println("");
            }
        }
    }

}
