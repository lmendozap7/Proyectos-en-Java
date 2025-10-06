/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2698;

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
        String cadena = entrada.next();
        int suma = 0;
        for (int i = 0; i < cadena.length(); i++) {
            char caracter = cadena.charAt(i);
            switch (caracter) {
                case 'A':
                    suma += 1;
                    break;
                case 'B':
                    suma += 2;
                    break;
                case 'C':
                    suma += 3;
                    break;
                case 'D':
                    suma += 4;
                    break;
                case 'E':
                    suma += 5;
                    break;
                case 'F':
                    suma += 6;
                    break;
                case 'G':
                    suma += 7;
                    break;
                case 'H':
                    suma += 8;
                    break;
                case 'I':
                    suma += 9;
                    break;
                case 'J':
                    suma += 10;
                    break;
                case 'K':
                    suma += 11;
                    break;
                case 'L':
                    suma += 12;
                    break;
                case 'M':
                    suma += 13;
                    break;
                case 'N':
                    suma += 14;
                    break;
                case 'O':
                    suma += 15;
                    break;
                case 'P':
                    suma += 16;
                    break;
                case 'Q':
                    suma += 17;
                    break;
                case 'R':
                    suma += 18;
                    break;
                case 'S':
                    suma += 19;
                    break;
                case 'T':
                    suma += 20;
                    break;
                case 'U':
                    suma += 21;
                    break;
                case 'V':
                    suma += 22;
                    break;
                case 'W':
                    suma += 23;
                    break;
                case 'X':
                    suma += 24;
                    break;
                case 'Y':
                    suma += 25;
                    break;
                case 'Z':
                    suma += 26;
                    break;

            }
        }
        System.out.println(suma);
    }

}
