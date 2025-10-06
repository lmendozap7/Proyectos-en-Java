/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2700;

import java.util.ArrayList;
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
        String primera = entrada.next();
        List<Character> letras1 = new ArrayList<>();
        for (int i = 0; i < primera.length(); i++) {
            letras1.add(primera.charAt(i));
        }
        String segunda = entrada.next();
        List<Character> letras2 = new ArrayList<>();
        for (int i = 0; i < segunda.length(); i++) {
            letras2.add(segunda.charAt(i));
        }
        List<Character> diferencia = new ArrayList<>(letras1);
        diferencia.removeAll(letras2);
        System.out.print("First:");
        for (Character diferencia1 : diferencia) {
            System.out.print(diferencia1);
        }
        System.out.println();
        diferencia = new ArrayList<>(letras2);
        diferencia.removeAll(letras1);
        System.out.print("Second:");
        for (Character diferencia1 : diferencia) {
            System.out.print(diferencia1);
        }
        System.out.println();
        List<Character> interseccion = new ArrayList<>(letras1);
        interseccion.retainAll(letras2);
        System.out.print("First&Second:");
        for (Character interseccion1 : interseccion) {
            System.out.print(interseccion1);
        }
        System.out.println();
    }

}
