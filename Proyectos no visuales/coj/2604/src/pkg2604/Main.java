/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2604;

import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author luism
 */
public class Main {
    
    static int convertirMorse(String parte) {
        int resultado = 0;
        for (int j = 0; j < parte.length(); j++) {
            if (parte.charAt(j) == '.') {
                resultado++;
            } else if (parte.charAt(j) == '-') {
                resultado += 5;
            } else if (parte.charAt(j) == ':') {
                resultado += 2;
            } else {
                resultado += 10;
            }
        }
        return resultado;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int longitud = entrada.nextInt(), resultado;
        longitud += longitud + 1;
        Stack<Integer> pila = new Stack<>();
        String parte;
        for (int i = 0; i < longitud; i++) {
            parte = entrada.next();
            if (!"*".equals(parte) && !"+".equals(parte)) {
                pila.push(convertirMorse(parte));
            } else if (parte.equals("*")) {
                pila.push(pila.pop() * convertirMorse(entrada.next()));
                i++;
            }
        }
        resultado = 0;
        for (Integer pila1 : pila) {
            resultado += pila1;
        }
        System.out.println(resultado);
    }
    
}
