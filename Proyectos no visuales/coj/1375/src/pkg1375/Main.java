package pkg1375;

import java.util.Scanner;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        HashMap<String, String> diccionario = new HashMap<>();
        diccionario.put("A", "A");
        diccionario.put("E", "3");
        diccionario.put("H", "H");
        diccionario.put("I", "I");
        diccionario.put("L", "L");
        diccionario.put("J", "J");
        diccionario.put("M", "M");
        diccionario.put("O", "O");
        diccionario.put("T", "T");
        diccionario.put("U", "U");
        diccionario.put("V", "V");
        diccionario.put("W", "W");
        diccionario.put("X", "X");
        diccionario.put("Y", "Y");
        diccionario.put("Z", "5");
        diccionario.put("1", "1");
        diccionario.put("2", "S");
        diccionario.put("3", "E");
        diccionario.put("5", "Z");
        diccionario.put("8", "8");
        while (entrada.hasNext()) {
            String cadena = entrada.next();
            StringBuilder reverso = new StringBuilder(cadena).reverse();
            int contMirror = 0;
            int contMirrorPalin = 0;
            int longitud = cadena.length() - 1;
            if (cadena.equals(reverso.toString())) {
                for (int i = 0; i < cadena.length(); i++) {
                    if (diccionario.containsKey(String.valueOf(cadena.charAt(i)))) {
                        if (diccionario.get(String.valueOf(cadena.charAt(i))).equals(String.valueOf(cadena.charAt(longitud)))) {
                            contMirrorPalin++;
                        }
                    }
                    longitud--;
                }
                if (contMirrorPalin == cadena.length()) {
                    System.out.println(cadena.concat(" -- is a mirrored palindrome.\n"));
                } else {
                    System.out.println(cadena.concat(" -- is a regular palindrome.\n"));
                }
            } else {
                for (int i = 0; i < cadena.length(); i++) {
                    if (diccionario.containsKey(String.valueOf(cadena.charAt(i)))) {
                        if (diccionario.get(String.valueOf(cadena.charAt(i))).equals(String.valueOf(cadena.charAt(longitud)))) {
                            contMirror++;
                        }
                    } else {
                        break;
                    }
                    longitud--;
                }
                if (contMirror == cadena.length()) {
                    System.out.println(cadena.concat(" -- is a mirrored string.\n"));
                } else {
                    System.out.println(cadena.concat(" -- is not a palindrome.\n"));
                }
            }
        }
    }
}
