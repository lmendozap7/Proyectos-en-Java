/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2519;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;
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
        int casos = Integer.parseInt(entrada.nextLine());
        Stack<Integer> pila = new Stack<>();
        Queue<Integer> cola = new ArrayDeque<>();
        Queue<Integer> colaPrioridad = new PriorityQueue<>();
        int resultado, numero1, numero2;
        for (int i = 0; i < casos; i++) {
            String arreglo[] = entrada.nextLine().split(" ");
            for (String arreglo1 : arreglo) {
                if (!arreglo1.matches("\\W")) {
                    pila.push(Integer.valueOf(arreglo1));
                    cola.offer(Integer.valueOf(arreglo1));
                    colaPrioridad.offer(Integer.valueOf(arreglo1));
                } else {
                    switch (arreglo1) {
                        case "+":
                            resultado = pila.pop() + pila.pop();
                            pila.push(resultado);
                            resultado = cola.poll() + cola.poll();
                            cola.offer(resultado);
                            resultado = colaPrioridad.poll() + colaPrioridad.poll();
                            colaPrioridad.offer(resultado);
                            break;
                        case "-":
                            numero2 = pila.pop();
                            numero1 = pila.pop();
                            resultado = numero1 - numero2;
                            pila.push(resultado);
                            numero2 = cola.poll();
                            numero1 = cola.poll();
                            resultado = numero1 - numero2;
                            cola.offer(resultado);
                            numero2 = colaPrioridad.poll();
                            numero1 = colaPrioridad.poll();
                            resultado = numero1 - numero2;
                            colaPrioridad.offer(resultado);
                            break;
                        default:
                            resultado = pila.pop() * pila.pop();
                            pila.push(resultado);
                            resultado = cola.poll() * cola.poll();
                            cola.offer(resultado);
                            resultado = colaPrioridad.poll() * colaPrioridad.poll();
                            colaPrioridad.offer(resultado);
                            break;
                    }
                }
            }
            System.out.println(pila.pop() + " " + cola.poll() + " " + colaPrioridad.poll());
        }
    }

}
