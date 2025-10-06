/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3017;

import java.util.Scanner;
import java.util.Stack;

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
        Stack<Integer> pila = new Stack<>();
        int resultado, numero1, numero2;
        while (entrada.hasNextLine()) {
            String arreglo[] = entrada.nextLine().split(" ");
            for (String arreglo1 : arreglo) {
                if (!arreglo1.matches("\\W")) {
                    pila.push(Integer.valueOf(arreglo1));
                } else {
                    if (arreglo1.equals("+")) {
                        resultado = pila.pop() + pila.pop();
                        pila.push(resultado);
                    }
                    if (arreglo1.equals("-")) {
                        numero2 = pila.pop();
                        numero1 = pila.pop();
                        resultado = numero1 - numero2;
                        pila.push(resultado);
                    }
                    if (arreglo1.equals("*")) {
                        resultado = pila.pop() * pila.pop();
                        pila.push(resultado);
                    }
                }
            }
            System.out.println(pila.pop());
        }
    }
}
