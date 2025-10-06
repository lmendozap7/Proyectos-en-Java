/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3150;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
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
        List<Character> letras = new ArrayList<>(26);
        List<Integer> contadores = new ArrayList<>(26);
        for (int i = 65; i <= 90; i++) {  //llenar las listas
            letras.add((char) i);  //llena con el alfabeto en mayusculas
            contadores.add(0);
        }
        String cadena = "";
        for (int i = 0; i < 4; i++) {
            cadena = cadena.concat(entrada.nextLine()); //las 4 lineas de texto
        }
        for (int i = 0; i < cadena.length(); i++) {
            if (letras.contains(cadena.charAt(i))) {    //aumentar los contadores
                contadores.set(letras.indexOf(cadena.charAt(i)), contadores.get(letras.indexOf(cadena.charAt(i))) + 1);
            }
        }
        int mayor = Collections.max(contadores);  //mayor valor para ciclo for
        int quitar = mayor, ultimo;    // valor mayor para comenzar a decrementar
        for (int i = 0; i < mayor; i++) {                              //altura del histograma
            ultimo = contadores.lastIndexOf(quitar);
            for (int j = 0; j <= ultimo; j++) { //ciclo hasta el ultimo mayor valor
                if (contadores.get(j) == quitar) {                    //si tiene el maximo valor
                    System.out.print("*");
                    contadores.set(j, contadores.get(j) - 1);         //quitar uno en contadores
                } else {
                    System.out.print(" ");
                }
                if (j != ultimo) {
                    System.out.print(" ");
                }
            }
            System.out.println();          //imprime la linea
            quitar--;
        }
        System.out.println("A B C D E F G H I J K L M N O P Q R S T U V W X Y Z");
    }
}
