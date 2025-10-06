/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3230;

import java.util.HashMap;
import java.util.Map;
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
        Map<Integer, Integer> digitos = new HashMap<>(9);
        for (int i = 1; i < 10; i++) {
            digitos.put(entrada.nextInt(), i);
        }
        String numero2 = "abc";
        String numero3 = "def";
        String numero4 = "ghi";
        String numero5 = "jkl";
        String numero6 = "mno";
        String numero7 = "pqrs";
        String numero8 = "tuv";
        String numero9 = "wxyz";
        String cadena = entrada.next();
        int longitud = cadena.length();
        String caracter;
        for (int i = 0; i < longitud; i++) {
            caracter = String.valueOf(cadena.charAt(i));
            if (numero2.contains(caracter)) {
                for (int j = 0; j < numero2.indexOf(caracter) + 1; j++) {
                    System.out.print(digitos.get(2));
                }
                if (i != longitud - 1 && numero2.contains(String.valueOf(cadena.charAt(i + 1)))) {
                    System.out.print("#");
                }
            } else if (numero3.contains(caracter)) {
                for (int j = 0; j < numero3.indexOf(caracter) + 1; j++) {
                    System.out.print(digitos.get(3));
                }
                if (i != longitud - 1 && numero3.contains(String.valueOf(cadena.charAt(i + 1)))) {
                    System.out.print("#");
                }
            } else if (numero4.contains(caracter)) {
                for (int j = 0; j < numero4.indexOf(caracter) + 1; j++) {
                    System.out.print(digitos.get(4));
                }
                if (i != longitud - 1 && numero4.contains(String.valueOf(cadena.charAt(i + 1)))) {
                    System.out.print("#");
                }
            } else if (numero5.contains(caracter)) {
                for (int j = 0; j < numero5.indexOf(caracter) + 1; j++) {
                    System.out.print(digitos.get(5));
                }
                if (i != longitud - 1 && numero5.contains(String.valueOf(cadena.charAt(i + 1)))) {
                    System.out.print("#");
                }
            } else if (numero6.contains(caracter)) {
                for (int j = 0; j < numero6.indexOf(caracter) + 1; j++) {
                    System.out.print(digitos.get(6));
                }
                if (i != longitud - 1 && numero6.contains(String.valueOf(cadena.charAt(i + 1)))) {
                    System.out.print("#");
                }
            } else if (numero7.contains(caracter)) {
                for (int j = 0; j < numero7.indexOf(caracter) + 1; j++) {
                    System.out.print(digitos.get(7));
                }
                if (i != longitud - 1 && numero7.contains(String.valueOf(cadena.charAt(i + 1)))) {
                    System.out.print("#");
                }
            } else if (numero8.contains(caracter)) {
                for (int j = 0; j < numero8.indexOf(caracter) + 1; j++) {
                    System.out.print(digitos.get(8));
                }
                if (i != longitud - 1 && numero8.contains(String.valueOf(cadena.charAt(i + 1)))) {
                    System.out.print("#");
                }
            } else {
                for (int j = 0; j < numero9.indexOf(caracter) + 1; j++) {
                    System.out.print(digitos.get(9));
                }
                if (i != longitud - 1 && numero9.contains(String.valueOf(cadena.charAt(i + 1)))) {
                    System.out.print("#");
                }
            }
        }
    }

}
