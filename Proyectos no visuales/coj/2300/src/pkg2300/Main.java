/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2300;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        BufferedReader entrada=new BufferedReader(new InputStreamReader(System.in));
        String palabra = entrada.readLine();
        int longitud = palabra.length(), contador = 0;
        for (int i = 0; i < longitud; i++) {
            switch (palabra.charAt(i)) {
                case 'A':
                case 'B':
                case 'C':
                    contador += 3;
                    break;
                case 'D':
                case 'E':
                case 'F':
                    contador += 4;
                    break;
                case 'G':
                case 'H':
                case 'I':
                    contador += 5;
                    break;
                case 'J':
                case 'K':
                case 'L':
                    contador += 6;
                    break;
                case 'M':
                case 'N':
                case 'O':
                    contador += 7;
                    break;
                case 'P':
                case 'Q':
                case 'R':
                case 'S':
                    contador += 8;
                    break;
                case 'T':
                case 'U':
                case 'V':
                    contador += 9;
                    break;
                case 'W':
                case 'X':
                case 'Y':
                case 'Z':
                    contador += 10;
            }
        }
        System.out.println(contador);
    }

}
